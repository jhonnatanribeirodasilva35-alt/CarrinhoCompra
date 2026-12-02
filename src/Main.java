void main() {
    Scanner leitor = new Scanner(System.in);

    String item;
    double preco;
    int quantidade;
    char simbolo = 'R';
    double total;


    System.out.println(" Qual item você deseja comprar?  ");
    item = leitor.nextLine();

    System.out.println("Qual o preço por unidade? ");
    preco = leitor.nextDouble();

    System.out.println("Quantos você deseja comprar? ");
    quantidade = leitor.nextInt();


    total = preco * quantidade;

    System.out.println("\nVocê comprou " + quantidade + " " + item + (quantidade > 1 ? "s": ""));
    System.out.println("Seu total é: " + simbolo + "$ " + total);


    leitor.close();
}