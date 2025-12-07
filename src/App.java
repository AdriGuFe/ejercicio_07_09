public class App {

    public static String EsParOImpar(int num){
        String parOImpar="";
        if (num%2==0){
            parOImpar+="par";
        }else{
            parOImpar+="impar";
        }
        return parOImpar;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Introduzca 8 números enteros, pulse INTRO después de cada número:");
        int[]num=new int[8];

        for (int i =0; i< num.length;i++){
            num[i]=Integer.parseInt(System.console().readLine());
        }
        for (int i=0;i<num.length;i++){
            System.out.println(num[i]+" "+EsParOImpar(num[i]));
        }
    }
}
