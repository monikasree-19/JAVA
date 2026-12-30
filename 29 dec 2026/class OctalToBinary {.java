class OctalToBinary {
public static void main(String[] args) {
int octal = 25;
int decimal = 0;
int power = 1;

```
    // Octal to Decimal   dry 
    while (octal > 0) {
        int remainder = octal % 10;
        decimal = decimal + remainder * power;
        power = power * 8;
        octal = octal / 10;
    }

    // Decimal to Binary
    int binary = 0;
    int position = 1;

    while (decimal > 0) {
        int remainder = decimal % 2;
        binary = binary + remainder * position;
        position = position * 10;
        decimal = decimal / 2;
    }

    System.out.println("Binary = " + binary);
}
```

}
