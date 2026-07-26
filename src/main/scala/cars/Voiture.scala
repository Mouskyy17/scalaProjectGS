package cars

import exceptions.SpeedRangeException

/**
 * Classe abstraite représentant une voiture de course.
 * Chaque sous-classe définit sa propre plage de vitesse autorisée (Partie 03, règle 2) :
 *   VoitureClassic    : 0  - 260 km/h
 *   VoitureSport      : 0  - 330 km/h
 *   VoitureSuperSport : 0  - 400 km/h
 */
abstract class Voiture(
    val vitesse: Double,
    val nom: String,
    val acceleration: Double, // 0 -> 100 km/h en secondes (plus petit = plus rapide)
    val moteur: String,
    val prix: Double,
    var nombreDeCourse: Int,
    val marque: String
) {

  // Plage de vitesse autorisée pour la sous-classe concernée
  def vitesseMin: Double
  def vitesseMax: Double

  // Validation appelée à la construction : si la vitesse est hors plage -> exception
  if (vitesse < vitesseMin || vitesse > vitesseMax) {
    throw SpeedRangeException(
      s"$nom ($typeVoiture) : vitesse $vitesse km/h hors plage autorisée [$vitesseMin, $vitesseMax]"
    )
  }

  def typeVoiture: String = this.getClass.getSimpleName

  def incrementerCourses(): Unit = nombreDeCourse += 1

  override def toString: String =
    f"$typeVoiture $marque $nom | vitesse=$vitesse%.1fkm/h | acceleration(0-100)=$acceleration%.2fs | " +
      f"moteur=$moteur | prix=$prix%.0f€ | courses=$nombreDeCourse"
}

class VoitureClassic(
    vitesse: Double,
    nom: String,
    acceleration: Double,
    moteur: String,
    prix: Double,
    nombreDeCourse: Int = 0,
    marque: String
) extends Voiture(vitesse, nom, acceleration, moteur, prix, nombreDeCourse, marque) {
  override def vitesseMin: Double = 0
  override def vitesseMax: Double = 260
}

class VoitureSport(
    vitesse: Double,
    nom: String,
    acceleration: Double,
    moteur: String,
    prix: Double,
    nombreDeCourse: Int = 0,
    marque: String
) extends Voiture(vitesse, nom, acceleration, moteur, prix, nombreDeCourse, marque) {
  override def vitesseMin: Double = 0
  override def vitesseMax: Double = 330
}

class VoitureSuperSport(
    vitesse: Double,
    nom: String,
    acceleration: Double,
    moteur: String,
    prix: Double,
    nombreDeCourse: Int = 0,
    marque: String
) extends Voiture(vitesse, nom, acceleration, moteur, prix, nombreDeCourse, marque) {
  override def vitesseMin: Double = 0
  override def vitesseMax: Double = 400
}
