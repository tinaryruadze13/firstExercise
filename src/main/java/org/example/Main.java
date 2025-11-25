package org.example;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        //პირველი დავალება
        //p იმიტომ ავიღე i-ის ნაცვლად,რომ ქვემოთ ვიყენებ i-ს სხვა დავალებაში
        int p=1;
        while (p<=10){
            System.out.println("3*"+p+"="+p*3);
            p++;
        }

        //მეორე დავალება
        Scanner scanner=new Scanner(System.in);
        System.out.println("შეიყვანეთ სასურველი წინადადება:");
        String text=scanner.nextLine();
        if(text.length()%2==0){
            System.out.println("ლუწი");
        }else{
            System.out.println("კენტი");
        }

        //მესამე დავალება
        int [] arr={0,1,2,3,4,5,6,7};
        for(int i=0;i<arr.length;i++){
            if(i != 5){
                System.out.println(arr[i]);
            }
        }

        //მეოთხე და მეხუთე დავალება(ერთიდაიგივე სტრინგზე და მასივზე გავაკეთე და ერთად ამიტომ მოვაქციე
        System.out.println("შემოიტანე ტექსტი:");
        String s=scanner.nextLine();
        char [] xmovani={'ა','ე','ი','ო','უ'};
        int count=0;
        //რამდენი ხმოვანია
        for(int i=0;i<s.length();i++){
            for(int j=0;j<xmovani.length;j++){
                if(s.charAt(i) == xmovani[j]){
                    count++;
                }
            }
        }
        //რამდენი თანხმოვანია
        int i=0;
        int j=0;
        int count1=0;
        //თანხმოვნების რაოდენობის ცვლადი
        int countTanx=0;
        while(i<s.length()){
            while (j<xmovani.length){
                if(s.charAt(i) == xmovani[j]){
                    count1++;
                }
                j++;
            }
            j=0;
            //ვამოწმებ თუ არცერთ ხმოვანს არ დაემთხვა
            if(count1 == 0){
                countTanx++;
            }
            count1=0;
            i++;
        }
        System.out.println("წინადადებაში:"+s+" არის "+count+" ხმოვანი");
        System.out.println("წინადადებაში: "+s+" არის "+countTanx+" თანხმოვანი");
    }
}
