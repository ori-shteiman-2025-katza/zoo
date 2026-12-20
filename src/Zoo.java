public class Zoo {
    public static int feedAll(Animal[] animals) {
        int totalFood = 0;
        for (Animal animal : animals) {
            animal.feed();
            totalFood += animal.dailyFoodGrams();
        }
        return totalFood;
    }

    public static void startSwimming(Swimmable[] swimmers) {
        for (Swimmable swimmer : swimmers) {
            swimmer.swim();
        }
    }

    public static void startFlying(Flyable[] flyers) {
        for (Flyable flyer : flyers) {
            flyer.fly();
        }
    }

    public static void main(String[] args) {
        Animal[] animals = {
                new Lion("leo", 120),
                new Duck("avi", 2, 80),
                new Penguin("moshe", 12, 70),
                new Eagle("ori", 5, 190),
                new Dolphin("noam", 150),
                new Duck("rio", 3, 95)
        };

        System.out.println("=== Feeding ===");
        int totalFood = feedAll(animals);
        System.out.println("Total food: " + totalFood + " g");

        int swimmerCount = 0;
        int flyerCount = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                swimmerCount++;
            }
            if (animal instanceof Flyable) {
                flyerCount++;
            }
        }

        Swimmable[] swimmers = new Swimmable[swimmerCount];
        Flyable[] flyers = new Flyable[flyerCount];

        int swimmerIndex = 0;
        int flyerIndex = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                swimmers[swimmerIndex++] = (Swimmable) animal;
            }
            if (animal instanceof Flyable) {
                flyers[flyerIndex++] = (Flyable) animal;
            }
        }

        System.out.println();
        System.out.println("=== Swimming ===");
        startSwimming(swimmers);

        System.out.println();
        System.out.println("=== Flying ===");
        startFlying(flyers);
    }
}

/*
תשובות לשאלות הבנה:

1. feed מוגדרת במחלקה Animal ולא דורסים אותה בשאר המחלקות
כשמפעילים אותה על פינגווין היא קוראת ל dailyFoodGrams של Penguin
ובתוך המתודה הזאת יש קריאה עם super למימוש של Bird ואז מוסיפים 200
אז גם Penguin וגם Bird משתתפים בחישוב

2. ב java מותר להגדיר מחלקה כאבסטרקטית גם אם כבר אין בה מתודות אבסטרקטיות
עושים את זה כדי שאי אפשר יהיה לעשות new Bird כי בגן חיות אין דבר כזה סתם עוף
יש רק סוגים ספציפיים כמו ברווז עיט או פינגווין

3. לא זה לא יעבור קומפילציה כי המשתנה מוגדר כ Animal ואין שם fly אז הקומפיילר לא נותן לקרוא לזה
כדי להפעיל את זה בצורה בטוחה בלי שיקרוס בודקים קודם עם instanceof שהאובייקט באמת מממש Flyable ואז עושים המרה
if (a instanceof Flyable) {
    ((Flyable) a).fly();
}

4. אם Bird הייתה מממשת את Flyable אז גם פינגווין היה נחשב מעופף למרות שהוא לא עף בכלל
הוא היה נכנס למערך של התעופה והיינו צריכים לכתוב לו מימוש ריק או משהו מוזר ב fly
וגם אם יוסיפו בעתיד עוד עופות שלא עפים זה סתם יסבך כי לא כל עוף יודע לעוף
*/