package aeb.proyecto.domain.usecase.habit

import aeb.proyecto.alarmmanager.NotificationUtils
import aeb.proyecto.room.entities.HabitDay
import aeb.proyecto.room.entities.relations.HabitWithDailyHabit
import aeb.proyecto.room.model.classes.DAILY_TAG
import aeb.proyecto.room.model.classes.MONTHLY_TAG
import aeb.proyecto.room.model.classes.RECURRING_TAG
import aeb.proyecto.room.model.classes.WEEKLY_TAG
import aeb.proyecto.room.repository.HabitWithDailyHabitRepo
import aeb.proyecto.room.repository.HabitWithNotificacionRepo
import kotlinx.coroutines.flow.Flow
import java.time.DayOfWeek
import java.time.LocalDate
import javax.inject.Inject

/**
 * Domain use case responsible for managing and querying daily habit tracking data
 * for the application's primary dashboard and reactive calendar interfaces.
 *
 * Coordinates time-windowed queries and CRUD transactions over individual
 * completion markers ([HabitDay]) and relational habit logs.
 *
 * @property habitWithDailyHabitRepo The repository contract managing relational habit-progress schemas.
 * @property habitWithNotificationRepo The repository contract managing habit-related notifications.
 * @property notificationUtils Utility class for handling alarm and notification operations.
 */
class GetDailyHabitUseCase @Inject constructor(
    private val habitWithDailyHabitRepo: HabitWithDailyHabitRepo,
    private val habitWithNotificationRepo: HabitWithNotificacionRepo,
    private val notificationUtils: NotificationUtils
){

    /**
     * Streams a collection of habits paired with their historical progression metrics, filtered
     * by a strict chronological time window and categorical tag classification.
     *
     * @param from The inclusive starting date boundary of the requested viewport.
     * @param to The inclusive ending date boundary of the requested viewport.
     * @param tag The semantic filter tag classifying the type of habits to retrieve.
     * @return A continuous reactive stream pipeline carrying the list of combined domain entities.
     */
    fun getDailyHabitsByType(from: LocalDate,to:LocalDate, tag: String): Flow<List<HabitWithDailyHabit>> {
        return habitWithDailyHabitRepo.getHabitWithDailyHabitsByDateAndType(from, to, tag)
    }

    /**
     * Streams the structural progression profile of a unique habit isolated within a specific date range.
     *
     * @param id The unique database key identifier of the target habit.
     * @param from The inclusive starting date boundary of the evaluation window.
     * @param to The inclusive ending date boundary of the evaluation window.
     * @return A continuous reactive stream pipeline emitting the habit profile or null if unmatched.
     */
    fun getHabitWithDailyHabitsByDate(id:Long,from: LocalDate,to:LocalDate): Flow<HabitWithDailyHabit?> {
        return habitWithDailyHabitRepo.getHabitWithDailyHabitsByDateToDate(id,from,to)
    }

    /**
     * Executes a synchronous lookup to find a specific completion log corresponding to a single calendar day.
     *
     * @param id The unique database key identifier of the parent habit.
     * @param date The exact calendar date targeted for lookup.
     * @return The specific [HabitDay] transaction token, or null if the habit was not logged on that date.
     */
    fun getDailyHabitByDate(id:Long,date:LocalDate): HabitDay?{
        return habitWithDailyHabitRepo.getHabitDay(date,id)
    }

    /**
     * Persists a new completion log entry ([HabitDay]) representing a successful habit iteration.
     *
     * @param habitDay The structural progress token containing execution metrics and the targeted timestamp.
     */
    fun insertHabitDay(habitDay: HabitDay){
        habitWithDailyHabitRepo.insertDailyHabit(habitDay)
    }

    /**
     * Mutates an existing completion log's structural parameters inside the storage pipeline.
     *
     * @param habitDay The modified structural progress token carrying updated metrics.
     */
    fun updateHabitDay(habitDay: HabitDay){
        habitWithDailyHabitRepo.updateDailyHabit(habitDay)
    }

    /**
     * Hard-deletes a specific day's completion record, reverting the habit status for that date to unexecuted.
     *
     * @param id The unique database key identifier of the parent habit.
     * @param date The exact target calendar date to be evicted from logs.
     */
    fun deleteHabitDay(id:Long,date:LocalDate){
        habitWithDailyHabitRepo.deleteHabitDay(id,date)
    }

    /**
     * Deletes a habit and its associated notifications and daily records.
     *
     * This function performs the following operations:
     * 1. Retrieves all notification IDs associated with the specified habit.
     * 2. Cancels any scheduled alarms for each of those notification IDs.
     * 3. Deletes the habit from the repository.
     *
     * @param id The unique identifier of the habit to be deleted.
     */
    fun deleteHabit(id:Long){
        val notificationIds = habitWithNotificationRepo.getAllNotificationsWithId(id).map { it.id }
        notificationIds.forEach { idNotification -> notificationUtils.cancelAlarm(idNotification) }
        habitWithDailyHabitRepo.deleteHabit(id)
    }

}