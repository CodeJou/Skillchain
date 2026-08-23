package skillchain;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
// Hier startet das Lernprojekt "skillchain"
		
		//(1 New) Array Skill-Objekte erzeugen
		Skill[] skill = new Skill[21];
		
		skill  [0] = new Skill(" Atemübung (5 Finger Technik)", "Achtsamkeit", 5, 4);
		skill  [1] = new Skill(" 5-4-3-Methode (sehen / hören)", "Achtsamkeit", 7, 3);
		skill  [2] = new Skill(" Aufräumen", "Achtsamkeit", 20, 2);
		skill  [3] = new Skill(" Finger beschäftigen(Trommeln / Fidget Spinner)", "Bewegen", 5, 3);
		skill  [4] = new Skill(" Sport treiben", "Bewegen", 30, 5);
		skill  [5] = new Skill(" Spaziergang", "Bewegen", 30, 4);
		skill  [6] = new Skill(" Muskeln anspannen / entspannen", "Bewegen", 10, 2);
		skill  [7] = new Skill(" Kalt Duschen", "Fühlen" , 15, 5);
		skill  [8] = new Skill(" Igelball anwenden", "Fühlen" , 10, 2);
		skill  [9] = new Skill(" Kühlakku anwenden", "Fühlen" , 10, 4);
		skill [10] = new Skill(" Barfuß laufen", "Fühlen" , 15, 3);
		skill [11] = new Skill(" Eiswürfel lutschen", "Fühlen" , 5, 3);
		skill [12] = new Skill(" Warmen Tee trinken", "Fühlen" , 5, 2);
		skill [13] = new Skill(" Kaltes Wasser über Hände / Gesicht", "Fühlen" , 2, 3);
		skill [14] = new Skill(" Ammoniak riechen", "Riechen" , 2, 5);
		skill [15] = new Skill(" Mentholstift riechen", "Riechen" , 2, 3);
		skill [16] = new Skill(" Saure / scharfe Bonbons lutschen", "Schmecken" , 2, 4);
		skill [17] = new Skill(" Nelken kauen", "Schmecken" , 2, 3);
		skill [18] = new Skill(" Emotionen erkennen/benennen (VEIN-AHA)", "Umgang mit Gefühlen" , 15, 3);
		skill [19] = new Skill(" Fakten prüfen", "Umgang mit Gefühlen" , 15, 4);
		skill [20] = new Skill(" Vorsicht Falle", "Umgang mit Gefühlen" , 15, 5);
		
		//(2 New) Array Stresslevel-Objekte erzeugen
		Stressbereich[] stressbereich = new Stressbereich [3];
		
		stressbereich [0] = new Stressbereich ("Geringes Stressniveau", 1, 39);
		stressbereich [1] = new Stressbereich ("Mittleres Stressniveau", 40, 69);
		stressbereich [2] = new Stressbereich ("Hochstress", 70, 100);

        

// Ab Hier Interaktion mit Benutzer
// Scanner implementieren
		Scanner scanner = new Scanner(System.in);

		// (3) Begrüßung
		begrueßung();

		// (4) Benutzerabfrage Stresseinschätzung
		abfrageStresseinschaetzung(stressbereich);
		int stressEinschaetzung = leseStressEinschaetzung(scanner);
		String einordnungStressbereich = pruefeEinordnungStressbereich(stressbereich, stressEinschaetzung);
		
        // (5) Benutzerabfrage verfügbare Zeit
		abfrageZeit();
		int zeit = leseZeit(scanner);

		// (6) Ausgabe eingegebener Werte
		werteAusgeben(stressEinschaetzung, zeit, einordnungStressbereich);

		// (7) Liste Skills 
		int [] passendeSkills = filterSkills(skill,stressEinschaetzung,zeit);
		ausgabeSkillListe (skill, passendeSkills);
		
		//(8) SkillChain
		ausgabeSkillchain(skill, passendeSkills, zeit);

// Schließt main ab
	}
//Ab hier Methoden
    //(3) Begrüßung
	public static void begrueßung() {
		System.out.println();
		System.out.println(
				"••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
		System.out.println();
		System.out.println("Hey...bist du angespannt? Kein Problem :-)");
		System.out.println("Lass uns gemeinsam dein Stresslevel ermitteln.");
		System.out.println(
				"Anhand deiner Daten gebe ich dir anschließend eine Empfehlung, wie du deine Anspannung regulieren kannst.");
		System.out.println();
	}

    //(4) Frage: Stresseinschätzung
	public static void abfrageStresseinschaetzung(Stressbereich[] stressbereich) {
		System.out.println("▶️ STRESS EINSCHÄTZEN ◀️");
		System.out.println();
		System.out.println(" 1 bis  39 → " + stressbereich[0].name);
		System.out.println("40 bis  69 → " + stressbereich[1].name);
		System.out.println("70 bis 100 → " + stressbereich[2].name);
		System.out.println();
		System.out.println("↪ Gib den für dich passenden Wert als ganze Zahl ein (Von 1 bis 100) :");
	}

    //(4) Lesen/Validieren Benutzereingabe zu Stresseinschätzung
	public static int leseStressEinschaetzung(Scanner scanner) {
		int benutzerEingabe;
		try {
			benutzerEingabe = pruefeEingabeWertStress(scanner);//Hilfsmethode A
		} catch (java.lang.NumberFormatException exception1) {
			System.out.println();
			System.out.println(
					"[ Meldung : Eingabe unzulässig! Bitte gib einen ganzen Zahlenwert im Wertebereich von 1 bis 100 an ]");
			benutzerEingabe = pruefeEingabeWertStress(scanner);
		}
		return benutzerEingabe;
	}

    //(4) Hilfsmethode A prüft Benutzereingabe
	public static int pruefeEingabeWertStress(Scanner scanner) {
		String benutzerEingabe = scanner.nextLine().replace(" ", "");//als String einlesen,dann Leerzeichen entfernen

		int wertStress = Integer.parseInt(benutzerEingabe);//String zu int

		while (wertStress < 1 || wertStress > 100)// Wertebereich prüfen
		{
			System.out.println();
			System.out.println(
					"[ Meldung : Eingabe entspricht nicht dem Wertebereich! Bitte gib einen ganzen Zahlenwert von 1 bis 100 an ]");
			wertStress = pruefeEingabeWertStress(scanner);
		}
		return wertStress;
	}

    //(5) Benutzerabfrage verfügbare Zeit
	public static void abfrageZeit() {
		System.out.println();
		System.out.println("▶️ ZEIT FÜR REGULIERUNG ANGEBEN ◀️");
		System.out.println();
		System.out.println("Skills benötigen mal mehr, mal weniger Zeitaufwand");
		System.out.println("↪ Gib jetzt ein, wieviele Minuten du aufwenden möchtest um dein Stresslevel zu senken :");
	}

    //(5) lese Zeit 
	public static int leseZeit(Scanner scanner) {
		int zeit;
		try {
			zeit = pruefeEingabeZeit(scanner);
		} catch (java.lang.NumberFormatException exception2) {
			System.out.println();
			System.out.println(
					"[ Meldung : Eingabe unzulässig! Bitte gib einen runden Zahlenwert für deinen Zeitaufwand in Minuten an ]");
			zeit = pruefeEingabeZeit(scanner);
		}
		return zeit;
	}

    //(5) Hilfsmethode B lese Zeit/Eingabe prüfen
	public static int pruefeEingabeZeit(Scanner scanner) {
		String eingabe = scanner.nextLine().replace(" ", "").replace("Minuten", "").replace("minuten", "");
		int zeit = Integer.parseInt(eingabe);

		return zeit;
	}

    //(6) Ausgabe der eingegebenen Werte
	public static void werteAusgeben(int stressEinschaetzung, int zeit, String einordnungStressbereich) {
		System.out.println();
		System.out.println();
		System.out.println("▶️ DEINE WERTE ◀️");
		System.out.println();
		System.out.println(
				"••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
		System.out.println();
		System.out.println("↪ Dein Stresslevel liegt bei " + stressEinschaetzung + " % ( " + einordnungStressbereich + " )");
		System.out.println("↪ Du möchtest " + zeit + " Minuten für die Regulierung aufwenden");
		System.out.println();
		System.out.println("[ INFO ]");
		System.out.println();
		System.out.println("Ich habe eine Liste mit durchführbaren Skills für dich.");
		System.out.println("Diese Liste habe ich anhand deiner angegebenen Zeit von " + zeit + " Minuten erstellt");
		System.out.println(
				"D.h das jeder angegebene Skill in der Anwendung weniger Zeit beantsprucht, als dir zur Verfügung steht.");
		System.out.println("Dies ist noch nicht deine Skillchain!");
		System.out.println();

	}

    //(6) Hilfsmethode C Benutzereingabe zur Stresseinschätzung dem Stressbereich zuordnen
	public static String pruefeEinordnungStressbereich(Stressbereich[]stressbereich, int stressEinschaetzung) {
		// For-Schleife durchläuft alle Stressbereiche
		for (int i = 0; i < stressbereich.length; i++) {
			//if Anweisung prüft den jeweiligen Stressbereich mithilfe der Methode pruefeStressbereich (Klasse Stressbereich)
			if (stressbereich[i].pruefeStressbereich(stressEinschaetzung)) {
				//Wenn die Benutzereingabe "stressEinschätzung" einem Bereich zugeordnet werden kann wird der dazugehörige Name des Bereichs ausgegeben
				return stressbereich[i].name;
			}
		}
		return "";//Java benötigt das zweite return (Falls Wert keinem Bereich zugeordnet werden kann)
	}

    //(7) Hilfmethode D: Liste Skills anhand von Benutzereingaben filtern
	public static int[] filterSkills(Skill[] skill, int stressEinschaetzung, int zeit) {
		
		// Array für passenden Skills
		int[] passendeSkills = new int[skill.length];
		int anzahlPassenderSkills = 0;
		
		//Läuft alle Skills durch	
		for (int i = 0; i < skill.length; i++)
		{
			if (skill[i].dauer<=zeit//filtert Skilldauer mit verfügbarer Zeit des Benutzers
					&&!(stressEinschaetzung >=70 // filtert Skills der Kategorie "Umgang mit Gefühlen" wenn StressEinschätzung gleich oder höher 70 ist
					&& skill [i].kategorie.equals("Umgang mit Gefühlen"))) {
			  
			   passendeSkills[anzahlPassenderSkills] = i;//Hinterlegt passenden Skill im Array
			   anzahlPassenderSkills++;//Erweitert platz im Array um 1
				}
         }
		return Arrays.copyOf(passendeSkills, anzahlPassenderSkills);// gibt anschließend Array-Liste mit gefilterten Skills aus (Arraygröße passt sich individuell an)
	}
	
	// (7) Liste gefilterter Skills ausgeben
	public static void ausgabeSkillListe (Skill[] skill, int[] passendeSkills)
	{
		String letzteKategorie = "";
		
		System.out.println();
		System.out.println("▶️ Deine Liste ◀️");
		
		for (int i = 0; i < passendeSkills.length; i++)
		{ 
			int index = passendeSkills[i];
			
			if (!skill[index].kategorie.equals(letzteKategorie)) //Zeigt Kategorie des Skills an, wenn die Kategorie noch nicht in der Liste angegeben wurde
			{
				System.out.println();
				System.out.println(skill[index].kategorie+" : ");
				letzteKategorie = skill[index].kategorie;
			}
			
		    System.out.println(skill[index].name);
		}
		    System.out.println();
	}
		
	//(8) Skillchain erstellen
	public static void berechneSkillChain(Skill[] skill, int[] passendeSkills, int zeit)
	{
		int verbrauchteZeit = 0; //Hilfsvariable A merkt sich wieviele Minuten die Skillchain bisher verbraucht hat
	
    // Um aus jeder Kategorie nur den ersten passenden Skill auswählen
		boolean achtsamkeitVorhanden = false;
		boolean bewegenVorhanden = false;
		boolean fuehlenVorhanden = false;
		boolean riechenVorhanden = false;
		boolean schmeckenVorhanden = false;
		boolean umgangVorhanden = false;

		for (int i = 0; i < passendeSkills.length; i++) {
			int index = passendeSkills[i];// Variable beinhaltet die Position des entsprechenden Arrays. index verknüpft
											// Skillnamen/Kategorie/Dauer ect. so miteinander
			

			if (skill[index].kategorie.equals("Achtsamkeit") && !achtsamkeitVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				
				achtsamkeitVorhanden = true;// damit nur ein Skill ausgegeben wird
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;//Erhöht den Wert um die Dauer des im Index hinterlegten Wertes
			}
			if (skill[index].kategorie.equals("Bewegen") && !bewegenVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				bewegenVorhanden = true;
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;
			}
			if (skill[index].kategorie.equals("Fühlen") && !fuehlenVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				fuehlenVorhanden = true;
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;
			}
			if (skill[index].kategorie.equals("Riechen") && !riechenVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				riechenVorhanden = true;
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;
			}
			if (skill[index].kategorie.equals("Schmecken") && !schmeckenVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				schmeckenVorhanden = true;
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;
			}
			if (skill[index].kategorie.equals("Umgang mit Gefühlen") && !umgangVorhanden && verbrauchteZeit+skill[index].dauer<=zeit) {
				System.out.println();
				System.out.println("       ↓");
				System.out.println();
				skill[index].skillAusgeben();
				umgangVorhanden = true;
				verbrauchteZeit = verbrauchteZeit+skill[index].dauer;
			}
				
		}
	
	}
	//(8)Skillchain ausgeben
	public static void ausgabeSkillchain(Skill [] skill,int [] passendeSkills,int zeit)
	{
		System.out.println();
		System.out.println();
		System.out.println("▶️ Deine SkillChain ◀️");
		System.out.println();
		System.out.println("     START");
		berechneSkillChain(skill, passendeSkills, zeit);
		System.out.println();
	}
	
}// Schließt Klasse ab



