package util;

public class CifradoCesar {
    
    public static String cifrar(String mensajeOriginal){
        String mensajeCifrado="";
        int len= mensajeOriginal.length();        
        for (int i = 0; i < len; i++) {
            char c= mensajeOriginal.charAt(i);
            int code= (int)c;
            code+=3;
            char nc=(char)code;
            mensajeCifrado+=nc;            
        }
        return mensajeCifrado;        
    }
    public static String descifrar(String mensajeOriginal){
        String mensajeCifrado="";
        int len= mensajeOriginal.length();        
        for (int i = 0; i < len; i++) {
            char c= mensajeOriginal.charAt(i);
            int code= (int)c;
            code-=3;
            char nc=(char)code;
            mensajeCifrado+=nc;            
        }
        return mensajeCifrado;        
    }
     
     public static void main(String[] args) {
        String mensaje="Hola mundo";
        
        String mensajeCifrado= cifrar(mensaje);
        String mensajeDescifrado= descifrar(mensajeCifrado);
        
         System.out.println(mensaje);
         System.out.println(mensajeCifrado);
         System.out.println(mensajeDescifrado);
        
    }
}
