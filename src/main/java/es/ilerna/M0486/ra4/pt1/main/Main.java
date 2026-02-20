package es.ilerna.M0486.ra4.pt1.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;

import es.ilerna.M0486.ra4.pt1.domain.Car;
import es.ilerna.M0486.ra4.pt1.domain.Motorcycle;
import es.ilerna.M0486.ra4.pt1.domain.Person;
import es.ilerna.M0486.ra4.pt1.domain.Plane;
import es.ilerna.M0486.ra4.pt1.domain.Student;
import es.ilerna.M0486.ra4.pt1.domain.Teacher;
import es.ilerna.M0486.ra4.pt1.domain.Vehicle;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int opcio;

		do {
			System.out.println("\n===== MENÚ PRINCIPAL =====");
			System.out.println("1) Fase 1: Crear dades de prova");
			System.out.println("2) Fase 2: Treure vehicles de persones");
			System.out.println("3) Fase 3: Actualitzar un vehicle");
			System.out.println("4) Fase 4: Carregar i visualitzar dades (db4o)");
			System.out.println("0) Sortir");
			System.out.print("Escull una opció: ");

			opcio = sc.nextInt();
			sc.nextLine();

			switch (opcio) {
				case 1:
					phase1();
					break;
				case 2:
					phase2();
					break;
				case 3:
					phase3();
					break;
				case 4:
					phase4();
					break;
				case 0:
					System.out.println("Fins aviat!");
					break;
				default:
					System.out.println("Opció incorrecta.");
			}

		} while (opcio != 0);

		sc.close();
	}
	
	private static void phase1() {
		ObjectContainer db = null;
		
		try {
			db = Db4oManager.open();
			
			Car car1 = new Car("Toyota", 2020, 18000.0f, 5, 5);
			Motorcycle motorcycle1 = new Motorcycle("Yamaha", 2021, 9000.0f, false);
			Plane plane1 = new Plane("Boeing", 2018, 900000.0f, 22222, false);
			
			Student student1 = new Student("Anna", "Lopez", 11111111, "STU001");
			student1.addVehicle(car1);
			
			Car car2 = new Car("Seat", 2022, 19999.0f, 5, 5);
			Motorcycle motorcycle2 = new Motorcycle("Yamaha", 2021, 9000.0f, false);
			
			Student student2 = new Student("Jordi", "Martinez", 22222222, "STU002");
			student2.addVehicle(motorcycle2);
			
			Plane plane2 = new Plane("Boeing", 2018, 900000.0f, 22222, false);
			
			Student student3 = new Student("Clara", "Sanchez", 33333333, "STU003");
			student3.addVehicle(plane2);
			
			Plane plane3 = new Plane("Cessna", 2015, 120000.0f, 11111, true);
			
			Teacher teacher1 = new Teacher("Joan", "Perez", 44444444, "TEA001");
			teacher1.addVehicle(plane3);
			
			Car car3 = new Car("Ford", 2019, 15000.0f, 3, 4);
			
			Teacher teacher2 = new Teacher("Maria", "Gomez", 55555555, "TEA002");
			teacher2.addVehicle(car3);
			
			Motorcycle motorcycle3 = new Motorcycle("Harley-Davidson", 2018, 20000.0f, true);
			
			Teacher teacher3 = new Teacher("Pere", "Ruiz", 66666666, "TEA003");
			teacher3.addVehicle(motorcycle3);
			
			db.store(student1);
			db.store(student2);
			db.store(student3);
			db.store(teacher1);
			db.store(teacher2);
			db.store(teacher3);
			
			db.commit();
			
			System.out.println("Fase 1: Dades creades i desades correctament a la base de dades.");
		} catch (Exception ex) {
			if (db != null) db.rollback();
			ex.printStackTrace();
		} finally {
			if (db != null) db.close();
		}
	}
	
	private static void phase2() {
		ObjectContainer db = null;
		
		try {
			db = Db4oManager.open();
			
			List<Person> persons = loadAll(db, Person.class);
			
			if (persons.isEmpty()) {
				System.out.println("No hi ha dades a la base de dades. Executa primer la Fase 1.");
				return;
			}
			
			for (Person p : persons) {
				if (p.getVehicles() != null && !p.getVehicles().isEmpty()) {
					p.removeVehicle(p.getVehicles().get(0));
					db.store(p);
				}
			}
			
			db.commit();
			
			System.out.println("Fase 2: Vehicles eliminats correctament.");
		} catch (Exception ex) {
			if (db != null) db.rollback();
			ex.printStackTrace();
		} finally {
			if (db != null) db.close();
		}
	}

	private static void phase3() {

		ObjectContainer db = null;
		List<Vehicle> vehicles = new ArrayList<>();
		
		try {
			db = Db4oManager.open();
			
			vehicles = loadAll(db, Vehicle.class);
			
			if (vehicles.isEmpty()) {
				System.out.println("Primer has de fer la Fase 1.");
				return;
			}

			Vehicle firstVehicle = vehicles.get(0);

			firstVehicle.setBrand("Seat");
			firstVehicle.setYear(2022);
			firstVehicle.setPrice(19999);
			
			db.store(firstVehicle);
			db.commit();
			
			System.out.println("Vehicle actualitzat: " + firstVehicle);
		} catch (Exception ex) {
			if (db != null) db.rollback();
			ex.printStackTrace();
		} finally {
			if (db != null) db.close();
		}
	}
	
	private static void phase4() {
		ObjectContainer db = null;
		
		try {
			db = Db4oManager.open();
			
			List<Person> persons = loadAll(db, Person.class);
			List<Vehicle> allVehicles = loadAll(db, Vehicle.class);
			
			if (persons.isEmpty() && allVehicles.isEmpty()) {
				System.out.println("No hi ha dades a la base de dades. Executa primer la Fase 1.");
				return;
			}
			
			System.out.println("\n===== DADES DE LA BASE DE DADES (db4o) =====");
			
			System.out.println("\n--- PERSONES (" + persons.size() + ") ---");
			for (Person p : persons) {
				System.out.println(p.toString());
				
				if (p.getVehicles() != null && !p.getVehicles().isEmpty()) {
					System.out.println("  Vehicles:");
					for (Vehicle v : p.getVehicles()) {
						System.out.println("   - " + v.toString());
					}
				} else {
					System.out.println("  Vehicles: (cap)");
				}
			}
			
			System.out.println("\n--- VEHICLES TOTALS (" + allVehicles.size() + ") ---");
			for (Vehicle v : allVehicles) {
				System.out.println(v.toString());
			}
		
		} catch (Exception ex) {
			if (db != null) db.rollback();
			ex.printStackTrace();
		} finally {
			if (db != null) db.close();
		}
	}
	
	private static <T> List<T> loadAll(ObjectContainer db, Class<T> clazz) {
		Query q = db.query();
		q.constrain(clazz);
		ObjectSet<T> set = q.execute();
		
		List<T> list = new ArrayList<>();
		while (set.hasNext()) list.add(set.next());
		return list;
	}
}
