public class App {
    public static void main(String[] args) throws Exception {
      

    //   runEjemplo1();
       // runEjemplo2();
        runEjemplo3();
        runEjemplo4();
        
    }
 /*
 *Metodo para validar un texto palindromo
  */
    
    private static void runEjemplo4() {
       String text = "radar";
       
       boolean res = isPalindromo(text, 0, text.length()-1);
       System.out.println("El texto es un palindromo:" + (res ? "SI" : "NO"));
       
       
    }

    private static boolean isPalindromo(String text, int inicio, int fin) {
       
        if( inicio >= fin)
            return true;

            if(text.charAt(inicio) != text.charAt(fin))
                return false;
        return isPalindromo(text, inicio + 1 , fin -1);

}

    
   

    /**
     * Maximo de un arreglo
     */
    private static void runEjemplo3() {
        
        int [] arr = new int[] { 10,9,5,6,3,11,22,4};
        int indice = 0;

        int max = maximo(arr, indice);

         System.out.println("El numero máximo del arreglo es:" + max);
    }


    private static int maximo(int[] arr, int indice) {
       
       
        if( arr == null && arr.length>=0) 

            throw new IllegalAccessError("arreglo no debe estar vacío");
        
         
          if( indice == arr.length-1)

            return arr[indice];
            
            int maxRestante = maximo(arr, indice + 1);
            return Math.max(arr[indice], maxRestante);   

    
    }

    /**
     * Contar los digitoa
     * vamos a llamar a un met recursivo 
     * contarDigitos(num)
     * 7351->4
     */

    // private static void runEjemplo2() {
      
    //     int num = 7351;
    //     int resultado = contarDigitos(num);
    //     System.out.println("La cantidad de digitos" + num + " es " + resultado);
    // }

    // private static int contarDigitos(int num) {
       
    //     if(num >= 0 && num < 10)
    //         return 1;

        
    //         int resultado = 1 + contarDigitos(num /10);

    //         System.out.println(resultado);
    //         return resultado;
    // }

    /**
     *  Suma de enteros consecutivos
     * 
     * Vamos a llamar a un met recurisvo 
     * sumaEnteros(num)
     * 
     * 5-> 5 + 4 + 3 + 2 +1 = 15
     */

    // private static void runEjemplo1() {
      
    //     int num = 100;
    //     int resultado = sumaEnteros(num);

    //     System.out.println("La suma de enteros del numero" + num + " es  "+ resultado);
     
    //         }

    // private static int sumaEnteros(int num) {
    //    if ( num == 1)
    //     return 1;

    //     int res = num + sumaEnteros(num - 1);
    //     System.out.println(res);
    //     return res;
    //    }
        
    }


