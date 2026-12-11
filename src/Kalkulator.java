public class Kalkulator {

    public static String zDziesietnego(int jakiSystem, int liczba){
        int temp = 0;
        String wynik = "";


        switch (jakiSystem) {
            case 2:
                temp = (int) (liczba / jakiSystem);
                wynik += (liczba % jakiSystem);
                while (temp > 0){

                }
                break;
        }
    }
}
