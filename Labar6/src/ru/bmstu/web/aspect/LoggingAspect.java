package ru.bmstu.web.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    // Перехватываем все методы обоих контроллеров.
    @Around("execution(* ru.bmstu.web.controller.*.*(..))")
    public Object log(ProceedingJoinPoint point) throws Throwable {
        long start = System.nanoTime();
        String method = point.getSignature().toShortString();

        System.out.println("Метод: " + method);
        System.out.println("Входные параметры: " + Arrays.toString(point.getArgs()));

        try {
            Object result = point.proceed(); // Вызываем настоящий метод контроллера.
            System.out.println("Результат: " + result);
            return result;
        } catch (Throwable e) {
            System.out.println("Ошибка: " + e.getMessage());
            throw e;
        } finally {
            double time = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("Время выполнения: %.3f мс%n", time);
        }
    }
}
