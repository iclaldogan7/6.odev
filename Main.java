Random rand = new Random();
int[] array1 = new int[5];
int[] array2 = new int[10];
int[] array3 = new int[15];

void main() {
    arrayOlusturma(array1);
    System.out.println(" ");
    arrayOlusturma(array2);
    System.out.println(" ");
    arrayOlusturma(array3);

    System.out.println(" ");

    System.out.println("Arraydeki sayıların kendi içlerinde toplamı:");
    arrayToplama(array1);
    System.out.println(" ");
    arrayToplama(array2);
    System.out.println(" ");
    arrayToplama(array3);

    System.out.println(" ");

    System.out.println("Arraydeki sayıların kendi içinde çarpımı:");
    arrayCarpma(array1);
    System.out.println(" ");
    arrayCarpma(array2);
    System.out.println(" ");
    arrayCarpma(array3);
}

public void arrayOlusturma(int[] array) {
    for(int i = 0; i < array.length; i++) {
        array[i] = rand.nextInt(1 , 91);
        System.out.println(array[i]);
    }
}

public void arrayToplama(int[] array) {
    int toplam = 0;
    for (int i = 0; i < array.length; i++) {
        toplam += array[i];
    }
    System.out.println(toplam);
}

public void arrayCarpma(int[] array) {
    long carpim = 1;
    for (int i = 0; i < array.length; i++) {
        carpim = carpim * array[i];
    }
    System.out.println(carpim);
}