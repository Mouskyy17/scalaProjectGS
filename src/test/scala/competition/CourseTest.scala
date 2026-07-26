package competition

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers
import cars.{VoitureClassic, VoitureSport}
import pilote.{ListPilotes, Pilote}
import exceptions.TypeCarException

class CourseTest extends AnyFunSpec with Matchers {

  def sportCar() = new VoitureSport(320, "911", 3.4, "6cyl", 150000, marque = "Porsche")
  def classicCar() = new VoitureClassic(200, "Clio", 7.0, "4cyl", 30000, marque = "Renault")

  def alonso() = new Pilote("Alonso", "Fernando", 44, sportCar(), experience = 20)
  def hamilton() = new Pilote("Hamilton", "Lewis", 41, sportCar(), experience = 18)
  def ocon() = new Pilote("Ocon", "Esteban", 29, classicCar(), experience = 9)

  def circuit() = Circuit("Monza", "Italie", 5.79, 4)

  describe("Course") {

    it("should be created without error when every pilot drives the required car type") {
      noException should be thrownBy Course("GP1", ListPilotes(alonso(), hamilton()), "2026-01-01", circuit(), "VoitureSport", 100000)
    }
    it("should throw TypeCarException when pilots drive different car types") {
      a[TypeCarException] should be thrownBy Course("GP1", ListPilotes(alonso(), ocon()), "2026-01-01", circuit(), "VoitureSport", 100000)
    }

    it("podiumRandom should return at most 3 pilots") {
      val course = Course("GP1", ListPilotes(alonso(), hamilton()), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.podiumRandom().length should be <= 3
    }
    it("podiumRandom should only contain pilots registered for the race") {
      val a = alonso(); val h = hamilton()
      val course = Course("GP1", ListPilotes(a, h), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.podiumRandom().foreach(p => List(a, h) should contain(p))
    }

    it("podiumCalcule should return at most 3 pilots") {
      val course = Course("GP1", ListPilotes(alonso(), hamilton()), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.podiumCalcule().length should be <= 3
    }
    it("podiumCalcule should rank the more experienced pilot first, all else equal") {
      val debutant = new Pilote("Debutant", "Jean", 20, sportCar(), experience = 0)
      val veteran = new Pilote("Veteran", "Paul", 50, sportCar(), experience = 30)
      val course = Course("GP1", ListPilotes(debutant, veteran), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.podiumCalcule().head shouldBe veteran
    }

    it("distribuerResultats should set the champion to the first pilot of the classement") {
      val a = alonso(); val h = hamilton()
      val course = Course("GP1", ListPilotes(a, h), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.distribuerResultats(List(a, h))
      course.champion shouldBe Some(a)
    }
    it("distribuerResultats should record a first-place result for the winner") {
      val a = alonso(); val h = hamilton()
      val course = Course("GP1", ListPilotes(a, h), "2026-01-01", circuit(), "VoitureSport", 100000)
      course.distribuerResultats(List(a, h))
      a.nombreVictoire shouldBe 1
    }
  }
}
