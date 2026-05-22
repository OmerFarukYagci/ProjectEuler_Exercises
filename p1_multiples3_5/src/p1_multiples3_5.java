public class p1_multiples3_5
{
    public static void main(String[] args)
    {
        int i = 0;
        int result = 0;

        while (i < 1000)
        {
            if ((i % 3 == 0) || (i % 5 == 0))
                result = result + i;
            i++;
        }
        System.out.println(result);
    }
}