package cars

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers
import exceptions.SpeedRangeException

class VoitureTest extends AnyFunSpec with Matchers {

  describe("Voiture") {

    it("typeVoiture should return the simple class name of a VoitureClassic") {
      val v = new VoitureClassic(200, "Clio RS", 7.0, "4 cylindres", 30000, marque = "Renault")
      v.typeVoiture shouldBe "VoitureClassic"
    }
    it("typeVoiture should return the simple class name of a VoitureSport") {
      val v = new VoitureSport(300, "911", 3.5, "6 cylindres", 150000, marque = "Porsche")
      v.typeVoiture shouldBe "VoitureSport"
    }

    it("a VoitureClassic within [0,260] should be created without error") {
      noException should be thrownBy new VoitureClassic(260, "Clio RS", 7.0, "4 cylindres", 30000, marque = "Renault")
    }
    it("a VoitureClassic above 260 km/h should throw SpeedRangeException") {
      a[SpeedRangeException] should be thrownBy new VoitureClassic(261, "Clio RS", 7.0, "4 cylindres", 30000, marque = "Renault")
    }

    it("a VoitureSport within [0,330] should be created without error") {
      noException should be thrownBy new VoitureSport(330, "911", 3.5, "6 cylindres", 150000, marque = "Porsche")
    }
    it("a VoitureSport above 330 km/h should throw SpeedRangeException") {
      a[SpeedRangeException] should be thrownBy new VoitureSport(331, "911", 3.5, "6 cylindres", 150000, marque = "Porsche")
    }

    it("a VoitureSuperSport within [0,400] should be created without error") {
      noException should be thrownBy new VoitureSuperSport(400, "Chiron", 2.4, "W16", 3000000, marque = "Bugatti")
    }
    it("a VoitureSuperSport above 400 km/h should throw SpeedRangeException") {
      a[SpeedRangeException] should be thrownBy new VoitureSuperSport(401, "Chiron", 2.4, "W16", 3000000, marque = "Bugatti")
    }

    it("incrementerCourses should increase nombreDeCourse by 1") {
      val v = new VoitureClassic(200, "Clio RS", 7.0, "4 cylindres", 30000, marque = "Renault")
      v.incrementerCourses()
      v.nombreDeCourse shouldBe 1
    }
    it("incrementerCourses called twice should increase nombreDeCourse by 2") {
      val v = new VoitureClassic(200, "Clio RS", 7.0, "4 cylindres", 30000, marque = "Renault")
      v.incrementerCourses()
      v.incrementerCourses()
      v.nombreDeCourse shouldBe 2
    }
  }
}
