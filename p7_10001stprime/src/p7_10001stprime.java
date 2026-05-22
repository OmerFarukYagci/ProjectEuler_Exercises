public class p7_10001stprime
{
    public static void main(String[] args)
    {
        int son_asal_sayi = 2;
        int toplam_asal_sayi = 0;
        int i = 2;
        while(toplam_asal_sayi < 10001)
        {
            boolean asal = true;
            int temp = 2;

            while(temp < i)
            {
                 if ((i % temp) == 0)
                 {
                     asal = false;
                     break;
                 }
                temp++;
            }

            if (asal)
            {
                toplam_asal_sayi++;
                son_asal_sayi = i;
            }
            i++;
        }
        System.out.println("Sonuç = " + son_asal_sayi);
    }
}
