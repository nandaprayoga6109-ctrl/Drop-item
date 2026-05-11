
import java.util.Scanner;

public class ArenaPertarungan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Musuh[] gelombangMonster = new Musuh[4];
        gelombangMonster[0] = new Slime();
        gelombangMonster[1] = new Naga();
        gelombangMonster[2] = new Slime();
        gelombangMonster[3] = new Zombie();

        System.out.println("======================================");
        System.out.println(" Arena RPG: Gelombang Monster ");
        System.out.println("======================================\n");
        System.out.println("AWAS! Sekelompok monster menghadang Anda! ");

        boolean isBermain = true;

        while (isBermain) {
            System.out.println("\n--- STATUS MONSTER ---");
            for (int i = 0; i < gelombangMonster.length; i++) {
                System.out.println((i + 1) + ". "
                        + gelombangMonster[i].namaMusuh + "(HP: "
                        + gelombangMonster[i].healthPoint + ")");
            }

            System.out.println("5. Kabur dari pertarungan");
            System.out.println("\nPilih target monster yang ingin diserang (1/2/3/4) atau 5 untuk kabur : ");

            int pilihanTarget = input.nextInt();

            if (pilihanTarget == 5) {
                System.out.println("Anda pengecut...");
                isBermain = false;
                continue;
            }

            if (pilihanTarget < 1 || pilihanTarget > 4) {
                System.out.println("Pilihan tidak valid! Anda membuang giliran.");
            } else {
                System.out.print("Masukkan kekuatan serangan anda (10 - 100): ");
                int power = input.nextInt();

                System.out.println("\n>>> HASIL SERANGAN ANDA <<<");
                int indeksMonster = pilihanTarget - 1;
                gelombangMonster[indeksMonster].terimaDamage(power);
                if (gelombangMonster[indeksMonster].healthPoint <= 0) {

                    System.out.println(
                    gelombangMonster[indeksMonster].namaMusuh +" telah dikalahkan!"
                 );

                 if(gelombangMonster[indeksMonster] instanceof BisaLoot){

                    BisaLoot lootMonster = (BisaLoot) gelombangMonster[indeksMonster];
                    lootMonster.jatuhkanItem();
                 }
            }

            System.out.println("\n <<< GILIRAN MONSTER MEMBALAS >>>");
            for (int i = 0; i < gelombangMonster.length; i++) {
                if (gelombangMonster[i].healthPoint > 0) {
                    Musuh monsterAktif = gelombangMonster[i];
                    monsterAktif.suaraKhas();
                    
                    if (monsterAktif instanceof Bisaterbang) {
                        System.out.println("[Peringatan Serangan Udara Terdeteksi]");
                        Bisaterbang monsterTerbang = (Bisaterbang) monsterAktif;
                        monsterTerbang.lepasLandas();
                        monsterTerbang.seranganUdara();
                    } else {
                        monsterAktif.serangPemain();
                    } 
                }
            }
        }
    }
    input.close();
        System.out.println("Pemain Berakhir Sampai jumpa di petualangan berikutnya...");
}
}