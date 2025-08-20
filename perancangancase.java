import java.util.Scanner;

public class perancangancase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukan warna lampu");
        String warna = input.nextLine();

        switch ("lampu") {
            case "merah":
            System.out.println("lampu merah, berhenti");
                break;
        case "kuning":
            System.out.println("lampu kuning, bersiap-siap");
                break;
        case "hijau":
            System.out.println("lampu hijau, jalan");
                break;
            default:
            System.out.println("salah ketik yaa");
                break;
            Throw new AssertionError("lampu tidak dikenali");

        
        

        }
        
    }
}