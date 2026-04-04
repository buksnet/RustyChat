import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatToTime(dateStr: String): String {
    val instant = Instant.parse(dateStr + "Z")
    val localTime = instant.atZone(ZoneId.systemDefault())
    return localTime.format(DateTimeFormatter.ofPattern("HH:mm"))
}