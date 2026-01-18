import java.util.ArrayList;

public class HabitManager {
    private ArrayList<Habit> habits = new ArrayList<>();

    public void tambahHabit(Habit habit) {
        habits.add(habit);
    }

    public void tampilkanHabit() {
        if (habits.isEmpty()) {
            System.out.println("Belum ada kebiasaan.");
            return;
        }

        for (int i = 0; i < habits.size(); i++) {
            System.out.println((i + 1) + ". " + habits.get(i));
        }
    }

    public Habit getHabit(int index) {
        if (index < 0 || index >= habits.size()) {
            return null;
        }
        return habits.get(index);
    }

    public boolean isEmpty() {
        return habits.isEmpty();
    }
}
