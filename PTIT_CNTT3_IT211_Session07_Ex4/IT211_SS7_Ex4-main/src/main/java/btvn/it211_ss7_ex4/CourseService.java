package btvn.it211_ss7_ex4;

import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public Object getCourseById(String courseId) {
        // Giả lập query DB không thấy
        boolean notFound = true;

        if (notFound) {
            // Cứ tự nhiên ném lỗi, không cần try-catch
            throw new ResourceNotFoundException("Khóa học với ID " + courseId + " đã bị xóa hoặc không tồn tại.");
        }

        return new Object(); // Trả về entity khóa học
    }
}
