package mainPackage

import scala.util.{Try, Success, Failure}
import cars.{Voiture, VoitureClassic, VoitureSport, VoitureSuperSport}
import pilote.{Pilote, ListPilotes}
import competition.{Circuit, Course}
import exceptions.{InvalideAgeException, SpeedRangeException, RankRaceException, TypeCarException}

object Main extends App {

  println("=== Etape 03 - Partie 04 : Main ===\n")

  // ---------------------------------------------------------------------
  // 1) Vérification de vitesse : try..catch..finally
  //    On tente de créer une VoitureSport avec une vitesse hors plage (0-330 km/h)
  // ---------------------------------------------------------------------
  println("--- 1) Vérification vitesse (try/catch/finally) ---")
  var voitureInvalideEvitee = false
  try {
    val voitureTropRapide = new VoitureSport(
      vitesse = 500, // hors plage -> doit lever SpeedRangeException
      nom = "Prototype-X",
      acceleration = 2.1,
      moteur = "V8 Turbo",
      prix = 250000,
      marque = "Vulcan"
    )
    println(s"Voiture créée sans erreur : $voitureTropRapide")
  } catch {
    case e: SpeedRangeException =>
      voitureInvalideEvitee = true
      println(s"[SpeedRangeException interceptée] ${e.getMessage}")
  } finally {
    println(s"Fin de la vérification de vitesse (exception évitée = $voitureInvalideEvitee)\n")
  }

  // ---------------------------------------------------------------------
  // Création des voitures valides utilisées pour la suite du programme
  // ---------------------------------------------------------------------
  val clio = new VoitureClassic(240, "Clio RS", 6.9, "4 cylindres", 35000, marque = "Renault")
  val megane = new VoitureClassic(255, "Megane RS", 6.0, "4 cylindres Turbo", 42000, marque = "Renault")
  val ferrari488 = new VoitureSport(330, "488 GTB", 3.0, "V8 Bi-Turbo", 260000, marque = "Ferrari")
  val porsche911 = new VoitureSport(310, "911 GT3", 3.4, "6 cylindres à plat", 190000, marque = "Porsche")
  val bugatti = new VoitureSuperSport(400, "Chiron", 2.4, "W16 Quad-Turbo", 3000000, marque = "Bugatti")
  val koenigsegg = new VoitureSuperSport(395, "Jesko", 2.5, "V8 Bi-Turbo", 2800000, marque = "Koenigsegg")

  // ---------------------------------------------------------------------
  // 2) Vérification d'âge : Try
  //    On tente de créer un pilote mineur -> InvalideAgeException
  // ---------------------------------------------------------------------
  println("--- 2) Vérification d'âge (Try) ---")
  val tentativePiloteMineur: Try[Pilote] = Try {
    new Pilote("Jeune", "Nino", 16, clio, experience = 0)
  }
  tentativePiloteMineur match {
    case Success(p) => println(s"Pilote créé : $p")
    case Failure(e: InvalideAgeException) => println(s"[InvalideAgeException interceptée via Try] ${e.getMessage}")
    case Failure(e) => println(s"Erreur inattendue : ${e.getMessage}")
  }
  println()

  // Pilotes valides utilisés pour la suite
  val alonso = new Pilote("Alonso", "Fernando", 44, ferrari488, experience = 22)
  val hamilton = new Pilote("Hamilton", "Lewis", 41, porsche911, experience = 18)
  val leclerc = new Pilote("Leclerc", "Charles", 26, ferrari488, experience = 8)
  val verstappen = new Pilote("Verstappen", "Max", 27, porsche911, experience = 10)

  val ocon = new Pilote("Ocon", "Esteban", 29, clio, experience = 9)
  val gasly = new Pilote("Gasly", "Pierre", 30, megane, experience = 9)

  // ---------------------------------------------------------------------
  // 3) Vérification du type de voiture par course : Option
  //    On tente de créer une course en mélangeant des types de voitures -> TypeCarException
  // ---------------------------------------------------------------------
  println("--- 3) Vérification du type de voiture (Option) ---")
  val circuitTest = Circuit("Circuit Test", "Nulle Part", 5.0, difficulte = 5)

  def creerCourseSecurisee(
      nom: String,
      pilotes: ListPilotes,
      date: String,
      circuit: Circuit,
      typeVoiture: String,
      gain: Double
  ): Option[Course] = Try(Course(nom, pilotes, date, circuit, typeVoiture, gain)).toOption

  val pilotesMelanges = ListPilotes(alonso, ocon) // ferrari488 (sport) + clio (classic) mélangés
  val courseInvalideOpt = creerCourseSecurisee(
    "Course Test",
    pilotesMelanges,
    "2026-01-01",
    circuitTest,
    "VoitureSport",
    100000
  )
  courseInvalideOpt match {
    case Some(course) => println(s"Course créée : $course")
    case None => println("[TypeCarException évitée via Option] La course n'a pas pu être créée : types de voiture mélangés")
  }
  println()

  // ---------------------------------------------------------------------
  // Circuits et courses valides pour la simulation
  // ---------------------------------------------------------------------
  val monza = Circuit("Monza", "Italie", 5.79, difficulte = 4)
  val monaco = Circuit("Monaco", "Monaco", 3.34, difficulte = 9)

  val pilotesSport = ListPilotes(alonso, hamilton, leclerc, verstappen)
  val pilotesClassic = ListPilotes(ocon, gasly)

  // ---------------------------------------------------------------------
  // Course 1 : podium généré aléatoirement
  // ---------------------------------------------------------------------
  println("--- Course 1 : Grand Prix de Monza (podium aléatoire) ---")
  val course1 = Course("Grand Prix de Monza", pilotesSport, "2026-03-15", monza, "VoitureSport", 500000)
  val podium1 = course1.podiumRandom()
  course1.distribuerResultats(podium1)
  println(course1)
  podium1.zipWithIndex.foreach { case (p, i) => println(s"  ${i + 1}. ${p.prenom} ${p.nom}") }
  println()

  // ---------------------------------------------------------------------
  // Course 2 : podium calculé selon vitesse, acceleration, experience et difficulté
  // ---------------------------------------------------------------------
  println("--- Course 2 : Grand Prix de Monaco (podium calculé) ---")
  val course2 = Course("Grand Prix de Monaco", pilotesSport, "2026-05-24", monaco, "VoitureSport", 750000)
  val podium2 = course2.podiumCalcule()
  course2.distribuerResultats(podium2)
  println(course2)
  podium2.zipWithIndex.foreach { case (p, i) => println(s"  ${i + 1}. ${p.prenom} ${p.nom}") }
  println()

  // ---------------------------------------------------------------------
  // Démonstration RankRaceException (try/catch classique)
  // ---------------------------------------------------------------------
  println("--- Vérification du classement (try/catch) ---")
  try {
    alonso.ajouterResultat("Course Bonus", 15, 1000) // 15 hors de [1,12] -> RankRaceException
  } catch {
    case e: RankRaceException => println(s"[RankRaceException interceptée] ${e.getMessage}")
  }
  println()

  // ---------------------------------------------------------------------
  // Palmarès finaux
  // ---------------------------------------------------------------------
  println("--- Palmarès des pilotes ---")
  List(alonso, hamilton, leclerc, verstappen).foreach { p =>
    println(p.informationPalmares)
    println()
  }

  // Filtrage des pilotes par type de voiture
  println("--- Pilotes en VoitureSport ---")
  println(pilotesSport.filtrerParTypeVoiture("VoitureSport"))
}
