package com.mycompany.thuchang3;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import javax.swing.AbstractButton;
import javax.swing.SwingWorker;

/** Chạy việc mạng ở luồng nền, khoá nút, trả kết quả về EDT. */
final class Async {

    /**
     * Không cho phép tạo đối tượng Async.
     * Lớp này chỉ dùng các phương thức tĩnh.
     */
    private Async() {
    }

    /**
     * Chạy một tác vụ trên luồng nền rồi trả kết quả về luồng giao diện.
     * Nút kích hoạt bị khóa trong lúc chạy và được mở lại khi xong.
     *
     * @param trigger nút bị khóa trong thời gian tác vụ chạy
     * @param work công việc cần chạy ở luồng nền
     * @param onDone hàm xử lý kết quả khi thành công
     * @param onError hàm xử lý lỗi khi tác vụ thất bại
     */
    static <T> void run(AbstractButton trigger, Callable<T> work,
                        Consumer<T> onDone, Consumer<Exception> onError) {
        trigger.setEnabled(false);
        new SwingWorker<T, Void>() {
            /**
             * Thực hiện công việc trên luồng nền và trả về kết quả.
             *
             * @return kết quả do công việc trả về
             * @throws Exception nếu công việc xảy ra lỗi
             */
            @Override
            protected T doInBackground() throws Exception {
                return work.call();
            }

            /**
             * Chạy khi tác vụ kết thúc: mở khóa nút và chuyển kết quả
             * hoặc lỗi cho hàm xử lý tương ứng.
             */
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
