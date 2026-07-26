package pilote

import cars.Voiture
import exceptions.{InvalideAgeException, RankRaceException}

/**
 * Represente un pilote de course.
 * `resultats` associe le nom d'une course à un couple (classement, gain empoché sur cette course).
 * Partie 03, règle 1 : un pilote ne doit pas être mineur -> age doit être > 18.
 * Partie 03, règle 3 : un classement de course doit être compris entre 1 et 12.
 */
class Pilote(
    val nom: String,
    val prenom: String,
    val age: Int,
    var voiture: Voiture,
    val experience: Int, // en nombre d'années
    private var resultats: Map[String, (Int, Double)] = Map.empty
) {

  if (age <= 18) {
    throw InvalideAgeException(s"$prenom $nom est mineur ou vient d'avoir 18 ans (age=$age), un pilote doit avoir plus de 18 ans")
  }

  /** Ajoute (ou remplace) le resultat d'un pilote pour une course donnée. */
  def ajouterResultat(course: String, classement: Int, gain: Double): Unit = {
    if (classement < 1 || classement > 12) {
      throw RankRaceException(
        s"Classement invalide ($classement) pour $prenom $nom sur la course '$course' : doit être compris entre 1 et 12"
      )
    }
    resultats += (course -> (classement, gain))
  }

  def palmares: Map[String, (Int, Double)] = resultats

  /** Le pilote a-t-il déjà été champion (c-à-d terminé 1er) d'au moins une course ? */
  def dejaChampion: Boolean = resultats.values.exists { case (classement, _) => classement == 1 }

  /** Nombre de victoires (classement == 1) */
  def nombreVictoire: Int = resultats.values.count { case (classement, _) => classement == 1 }

  /** Nombre de fois sur le podium (classement <= 3) */
  def nombreFoisEnPodium: Int = resultats.values.count { case (classement, _) => classement <= 3 }

  /** Total des gains cumulés sur toutes les courses disputées */
  def totalDesGain: Double = resultats.values.map(_._2).sum

  /** Résumé du palmares du pilote, sous forme de chaine de caractères */
  def informationPalmares: String = {
    val entetes =
      f"Palmarès de $prenom $nom : ${nombreVictoire} victoire(s), ${nombreFoisEnPodium} podium(s), " +
        f"gains cumulés = ${totalDesGain}%.0f€, champion = $dejaChampion"
    val details = resultats
      .map { case (course, (classement, gain)) => f"  - $course : classé $classement, gain=$gain%.0f€" }
      .mkString("\n")
    if (resultats.isEmpty) entetes else s"$entetes\n$details"
  }

  override def toString: String =
    f"Pilote($prenom $nom, age=$age, experience=${experience}ans, voiture=${voiture.typeVoiture} ${voiture.nom})"
}

object Pilote {
  def apply(
      nom: String,
      prenom: String,
      age: Int,
      voiture: Voiture,
      experience: Int,
      resultats: Map[String, (Int, Double)] = Map.empty
  ): Pilote = new Pilote(nom, prenom, age, voiture, experience, resultats)
}
