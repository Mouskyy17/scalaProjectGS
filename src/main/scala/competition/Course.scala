package competition

import scala.util.Random
import pilote.{ListPilotes, Pilote}
import exceptions.TypeCarException

/**
 * Represente une course.
 * Partie 03, règle 4 : une course ne peut avoir qu'un seul type de voiture.
 * `typeVoiture` fixe le type autorisé (ex: "VoitureSport") ; tous les pilotes inscrits
 * doivent piloter une voiture de ce type, sinon TypeCarException est levée à la construction.
 */
class Course(
    val nom: String,
    val listePilotes: ListPilotes,
    val date: String,
    val circuit: Circuit,
    val typeVoiture: String,
    val gain: Double
) {

  private val autresTypes = listePilotes.toList.filterNot(_.voiture.typeVoiture == typeVoiture)
  if (autresTypes.nonEmpty) {
    val fautifs = autresTypes.map(p => s"${p.prenom} ${p.nom} (${p.voiture.typeVoiture})").mkString(", ")
    throw TypeCarException(
      s"La course '$nom' n'autorise que le type '$typeVoiture' mais des pilotes ont un autre type: $fautifs"
    )
  }

  var champion: Option[Pilote] = None

  /** Podium (top 3) déterminé purement au hasard, parmi les pilotes inscrits. */
  def podiumRandom(): List[Pilote] = {
    val melange = Random.shuffle(listePilotes.toList)
    melange.take(math.min(3, melange.length))
  }

  /**
   * Podium (top 3) calculé selon les attributs des pilotes/voitures et la difficulté du circuit :
   * un score plus élevé = meilleure performance. On combine vitesse, acceleration (plus petite =
   * meilleure, donc on l'inverse), experience du pilote, et on pénalise selon la difficulté du circuit.
   */
  def podiumCalcule(): List[Pilote] = {
    def score(p: Pilote): Double = {
      val v = p.voiture.vitesse
      val accInverse = 1.0 / math.max(p.voiture.acceleration, 0.1) // plus petite acceleration -> meilleur score
      val exp = p.experience
      val penaliteDifficulte = circuit.difficulte * 1.5
      (v * 0.5) + (accInverse * 100) + (exp * 3) - penaliteDifficulte
    }
    listePilotes.toList.sortBy(p => -score(p)).take(math.min(3, listePilotes.taille))
  }

  /**
   * Enregistre les résultats d'un podium calculé (ou random) : attribue un classement
   * (1, 2, 3, ...) et une part du gain total à chaque pilote du classement fourni,
   * puis désigne le champion de la course.
   */
  def distribuerResultats(classement: List[Pilote]): Unit = {
    val partsGain = List(0.5, 0.3, 0.2) // 50%/30%/20% du gain pour les 3 premiers
    classement.zipWithIndex.foreach { case (p, i) =>
      val part = if (i < partsGain.length) gain * partsGain(i) else 0.0
      p.ajouterResultat(nom, i + 1, part)
    }
    champion = classement.headOption
  }

  override def toString: String =
    f"Course($nom, date=$date, circuit=${circuit.nom}, type=$typeVoiture, gain=${gain}%.0f€, " +
      s"champion=${champion.map(p => s"${p.prenom} ${p.nom}").getOrElse("non déterminé")})"
}

object Course {
  def apply(
      nom: String,
      listePilotes: ListPilotes,
      date: String,
      circuit: Circuit,
      typeVoiture: String,
      gain: Double
  ): Course = new Course(nom, listePilotes, date, circuit, typeVoiture, gain)
}
