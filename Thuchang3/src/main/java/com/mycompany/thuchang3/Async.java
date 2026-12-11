package com.mycompany.thuchang3;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import javax.swing.AbstractButton;
import javax.swing.SwingWorker;

/** Chạy việc mạng ở luồng nền, khoá nút, trả kết quả về EDT. */
final class Async {

    private Async() {
    }

    static <T> void run(AbstractButton trigger, Callable<T> work,
                        Consumer<T> onDone, Consumer<Exception> onError) {
        trigger.setEnabled(false);
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return work.call();
            }

            @Override
            protected void done() {
                trigger.setEnabled(true);
                try {
                    onDone.accept(get());
                } catch (Exception e) {
                    onError.accept(e);
                }
            }
        }.execute();
    }
}
