**Handwerker-Informationssystem**

Desktop-Anwendung zur Verwaltung von Kunden, Aufträgen und Ressourcen eines Handwerksbetriebs, inklusive Stundenerfassung und Rechnungserstellung.

Das ist ein freiwilliges Projekt aus meinem 3. Semester (Wirtschaftsinformatik, Hochschule Osnabrück, Modul OOP3). Es geht über den Pflichtumfang hinaus. Ich habe es gebaut, um Java, JPA und JavaFX praktisch zu vertiefen.

**Funktionen**

    Kunden (mit Adresse), Ressourcen und Aufträge anlegen, anzeigen und löschen
    Ressourcen einem Auftrag zuordnen und Stunden erfassen (Einsatz mit Stunden und Stundensatz)
    Gesamtkosten eines Auftrags berechnen, Auftrag als beendet markieren
    Beendete, noch nicht abgerechnete Aufträge anzeigen, Rechnung am Bildschirm ausgeben und den Auftrag als abgerechnet markieren

**Technologien**

    Java 21, Maven
    JavaFX 19 mit FXML (Oberfläche, mehrere Screens über einen zentralen ScreensController)
    JPA mit EclipseLink 4.0.2 auf einer Oracle-Datenbank
        Entities mit @OneToOne, @ManyToOne, @OneToMany(mappedBy), Cascading
        NamedQueries (JPQL) mit Parametern
        generisches DAO (GenericDAO)
    Stream API zum Filtern und Aggregieren von Daten
    JUnit 5 für Tests der Anwendungsfälle
    Schichtenarchitektur mit Interfaces (Oberfläche, Anwendungslogik/Verwalter, Datenzugriff)
    Der gesamte Entwicklungsprozess wurde mit Git versioniert.

**Projektstruktur**

de.oop3.awk.model Entities (Kunde, Adresse, Auftrag, Einsatz, Ressource), de.oop3.awk.usecase Interfaces der Verwalter, de.oop3.awk.usecase.impl Verwalter und GenericDAO, de.oop3.dlg JavaFX-Controller und Screen-Verwaltung, src/test JUnit-Tests

**Ausführen**

Die Anwendung benötigt eine Oracle-Datenbank. Die Zugangsdaten stehen in "src/main/resources/META-INF/persistence.xml" und müssen angepasst werden (im Repository steht ein Platzhalter. Wichtig: Datenbankverbindung anpassen). Start über: de.oop3.application.HauptmenueLauncher.
