Thread - esercizio 5

- creare un file "elencoNumeri.txt" che contiene N numeri uno
sotto l'altro, il primo numero deve essere la lunghezza della
sequenza (es. se hai intenzione di scrivere 10 numeri, scrivi
come primo numero 10).
1) creare una classe SommaPariSenzaThread con il metodo
main:
-caricare in un vettore di interi (int[] v) tutti i
numeri del file di testo.
-scrivere una funzione static che si chiama sommaPari
che come risultato fornisce un intero e come parametro ha
un vettore di interi (int v[]).
2) creare la classe SommaPariThread che estende la classe
Thread e che serve per cercare su una parte del vettore
v[].
- Serve un costruttore, un metodo getSomma() che
restituisca la somma e l’implementazione del metodo run
che calcola la somma dei numeri pari all’interno del
vettore.
3) creare classe SommaPariConThread con metodo main()e che
usa un solo Thread per fare la ricerca
4) modifica la classe SommaPariConThread con due Thread