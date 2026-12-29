import com.mftplus.communication.exception.MessageNotFoundException;
import com.mftplus.communication.exception.NotificationNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * مدیریت استثنای پیدا نشدن پیام.
 *
 * @param ex استثنای رخ‌داده
 * @return ساختار خطای استاندارد با وضعیت 404
 */
@ExceptionHandler(MessageNotFoundException.class)
public ResponseEntity<Map<String, Object>> handleMessageNotFoundException(
        MessageNotFoundException ex
) {
    return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
}

// ====================== مدیریت خطاهای اعلان ======================

/**
 * مدیریت استثنای پیدا نشدن اعلان.
 *
 * @param ex استثنای رخ‌داده
 * @return ساختار خطای استاندارد با وضعیت 404
 */
@ExceptionHandler(NotificationNotFoundException.class)
public ResponseEntity<Map<String, Object>> handleNotificationNotFoundException(
        NotificationNotFoundException ex
) {
    return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
}

// ====================== متد کمکی ساخت پاسخ خطا ======================

/**
 * متد کمکی برای ایجاد خروجی یکپارچه JSON خطاها.
 *
 * @param status وضعیت HTTP مناسب
 * @param message پیام شرح خطا
 * @return شیء ResponseEntity حاوی جزئیات خطا
 */
private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String message) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", Instant.now().toString());
    body.put("status", status.value());
    body.put("error", status.getReasonPhrase());
    body.put("message", message);
    return new ResponseEntity<>(body, status);
}
}