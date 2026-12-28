# Business rules

## Booking

1. The shop is open from 09:00 to 20:00. An appointment must start at or after 09:00 and end at or before 20:00.
2. Each professional has a lunch break, 12:00 to 13:00 by default, which can be changed. An appointment cannot overlap it.
3. The shop is closed on Mondays and holidays. The shop registers its own list of holidays.
4. An appointment cannot start in the past.
5. An appointment must be booked at least 10 minutes before it starts. Exactly 10 minutes is allowed.
6. A professional cannot have overlapping appointments. An appointment may start exactly when another ends.

## Time off

7. A professional can take time off: part of a day or full days.
8. Time off is refused if the professional has an active appointment during that period. They must cancel or reschedule it first.

## Cancellation

9. A customer can cancel until 23:59 on the day before the appointment.
10. A professional can cancel at any time before the appointment starts.
11. A cancelled appointment frees its time slot and cannot be cancelled again.
