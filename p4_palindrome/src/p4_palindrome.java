public class p4_palindrome
{
    public static int basamak_sayisi(int temp)
    {
        int i = 1;
        while (temp / 10 != 0)
        {
            i++;
            temp = temp / 10;
        }
        return i;
    }

    public static void main(String[] args)
    {
        int islem_sayaci = 0;
        int palindrom_sayaci = 0;
        int print_sayi1 = 0;
        int print_sayi2 = 0;
        int sonuc = 0;
        int birinci_sayi = 999;

        while (birinci_sayi > 99)
        {
            int ikinci_sayi = birinci_sayi;
            while(ikinci_sayi > 99)
            {
                int sayi = birinci_sayi * ikinci_sayi;
                islem_sayaci++;

                int i = basamak_sayisi(sayi);

                int basamak_sagdan = 1;
                while(i > 0)
                {
                    int basamak_soldan = 1;
                    int j = i - 1;
                    while (j > 0)
                    {
                        basamak_soldan = basamak_soldan * 10;
                        j--;
                    }
                    int soldan_rakam = (sayi / basamak_soldan) % 10;
                    int sagdan_rakam = (sayi / basamak_sagdan) % 10;
                    if (sagdan_rakam != soldan_rakam)
                        break;
                    basamak_sagdan = basamak_sagdan * 10;
                    i--;
                }

                if (i == 0)
                {
                    palindrom_sayaci++;
                }

                if ((i == 0) && sayi > sonuc)
                {
                    print_sayi1 = birinci_sayi;
                    print_sayi2 = ikinci_sayi;
                    sonuc = sayi;
                }
                ikinci_sayi--;
            }
            birinci_sayi--;
        }
        System.out.println("Toplam İşlem : " + islem_sayaci);
        System.out.println("Bulunan palindrom sayı adedi: " + palindrom_sayaci);
        System.out.println("Sayi 1 : " + print_sayi1 + " Sayi 2 : " + print_sayi2);
        System.out.println("! SONUÇ !  = " + sonuc);
    }
}