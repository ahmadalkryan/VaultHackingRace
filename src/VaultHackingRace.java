
public class VaultHackingRace {
    public static void main(String[] args) {
        System.out.println(" VaultHackingRace start !");
        System.out.println("==========================");


        Vault vault = new Vault();


        AscendingHackerThread ascendingHacker = new AscendingHackerThread(vault);
        DescendingHackerThread descendingHacker = new DescendingHackerThread(vault);
        PoliceThread police = new PoliceThread();


        ascendingHacker.start();
        descendingHacker.start();
        police.start();

        try {

            ascendingHacker.join();
            descendingHacker.join();
            police.join();
        } catch (InterruptedException e) {
            System.out.println("تمت مقاطعة البرنامج الرئيسي!");
        }

        System.out.println("نهاية البرنامج");
    }
}

//ماذا لو كانت كلمة السر 5000؟
//
//كلا القرصانين سيصلان تقريباً في نفس الوقت
//
//الفائز يعتمد على جدولة النظام
//
//كيف يمكن تحسين الأداء؟
//
//استخدام خوارزمية بحث ثنائي
//
//تقسيم العمل بين عدة نياسب
//
//مخاطر System.exit():
//
//إنهاء مفاجئ قد يسبب فقدان بيانات

