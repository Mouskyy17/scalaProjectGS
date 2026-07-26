package exceptions

/** Levée quand un pilote est mineur (age <= 18 ans) */
final case class InvalideAgeException(message: String) extends Exception(message)

/** Levée quand la vitesse d'une voiture ne respecte pas la plage de sa categorie */
final case class SpeedRangeException(message: String) extends Exception(message)

/** Levée quand un classement de course n'est pas compris entre 1 et 12 */
final case class RankRaceException(message: String) extends Exception(message)

/** Levée quand une course contient plusieurs types de voiture différents */
final case class TypeCarException(message: String) extends Exception(message)
