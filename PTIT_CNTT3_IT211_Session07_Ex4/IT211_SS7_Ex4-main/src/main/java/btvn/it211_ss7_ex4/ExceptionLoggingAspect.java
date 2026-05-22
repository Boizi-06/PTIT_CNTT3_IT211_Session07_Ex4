package btvn.it211_ss7_ex4;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ExceptionLoggingAspect {

    // Quét tất cả các hàm trong gói service
    @AfterThrowing(pointcut = "execution(* btvn.it211_ss7_ex4.*.*(..))", throwing = "ex")
    public void logExceptionInternally(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] methodArgs = joinPoint.getArgs();

        System.err.println("========== [AUDIT LOG NỘI BỘ] ==========");
        System.err.println("Lỗi xảy ra tại hàm: " + methodName);
        System.err.println("Tham số đầu vào: " + Arrays.toString(methodArgs));
        System.err.println("Thông điệp lỗi: " + ex.getMessage());
        System.err.println("Chi tiết mã nguồn (StackTrace) để debug:");
        ex.printStackTrace(System.err);
        System.err.println("========================================");
    }
}
