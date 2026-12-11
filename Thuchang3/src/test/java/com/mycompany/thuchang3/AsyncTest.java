package com.mycompany.thuchang3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;

class AsyncTest {

    @Test
    void returnsResultAndReenablesButton() throws Exception {
        JButton button = new JButton();
        CompletableFuture<String> result = new CompletableFuture<>();

        SwingUtilities.invokeAndWait(
                () -> Async.<String>run(button, () -> "ok", result::complete, result::completeExceptionally));

        assertEquals("ok", result.get(5, TimeUnit.SECONDS));
        assertTrue(button.isEnabled());
    }

    @Test
    void reportsErrorAndReenablesButton() throws Exception {
        JButton button = new JButton();
        AtomicReference<Exception> error = new AtomicReference<>();
        CountDownLatch finished = new CountDownLatch(1);

        SwingUtilities.invokeAndWait(() -> Async.<String>run(button,
                () -> {
                    throw new Exception("boom");
                },
                r -> finished.countDown(),
                e -> {
                    error.set(e);
                    finished.countDown();
                }));

        assertTrue(finished.await(5, TimeUnit.SECONDS));
        assertNotNull(error.get());
        assertTrue(button.isEnabled());
    }
}
