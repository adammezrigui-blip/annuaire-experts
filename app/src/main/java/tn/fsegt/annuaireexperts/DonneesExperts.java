package tn.fsegt.annuaireexperts;

import java.util.ArrayList;

public class DonneesExperts {
    // il base de donnee il locale feha 12 expert andhom esm , metier , mail , age , tarif se3a , tel , etc... 
    public static ArrayList<Expert> getExperts() {
        ArrayList<Expert> liste = new ArrayList<>();
        liste.add(new Expert("Ali Ben Salah","Plombier",45,"22111111","ali@mail.tn",36.8065,10.1815,true, android.R.drawable.ic_menu_compass));
        liste.add(new Expert("Sami Trabelsi","Serrurier",60,"22222222","sami@mail.tn",36.8008,10.1805,false, android.R.drawable.ic_lock_lock));
        liste.add(new Expert("Mohamed Karim","Réparateur Telecom",55,"22333333","mk@mail.tn",36.8120,10.1900,true, android.R.drawable.ic_menu_call));
        liste.add(new Expert("Nizar Bouzid","Réparateur Machine Café",70,"22444444","nizar@mail.tn",36.7900,10.1700,false, android.R.drawable.ic_menu_manage));
        liste.add(new Expert("Hatem Mansour","Électricien",40,"22555555","hatem@mail.tn",36.7950,10.1750,true, android.R.drawable.ic_menu_agenda));
        liste.add(new Expert("Ridha Gharbi","Plombier",80,"22666666","ridha@mail.tn",36.8200,10.1950,false, android.R.drawable.ic_menu_compass));
        liste.add(new Expert("Bilel Hamdi","Frigoriste",65,"22777777","bilel@mail.tn",36.8150,10.1850,true, android.R.drawable.ic_menu_manage));
        liste.add(new Expert("Yassine Ayari","Serrurier",35,"22888888","yassine@mail.tn",36.7990,10.1790,true, android.R.drawable.ic_lock_lock));
        liste.add(new Expert("Walid Slimani","Réparateur Telecom",90,"22999999","walid@mail.tn",36.8010,10.1810,false, android.R.drawable.ic_menu_call));
        liste.add(new Expert("Fethi Jaziri","Électricien",50,"22101010","fethi@mail.tn",36.8080,10.1830,true, android.R.drawable.ic_menu_agenda));
        liste.add(new Expert("Karim Nasri","Frigoriste",75,"22111110","karim@mail.tn",36.7930,10.1740,false, android.R.drawable.ic_menu_manage));
        liste.add(new Expert("Anis Ben Amor","Plombier",30,"22121212","anis@mail.tn",36.8170,10.1880,true, android.R.drawable.ic_menu_compass));
        return liste;
    }
}