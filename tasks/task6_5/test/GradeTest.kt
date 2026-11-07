// Task 6.5: unit tests for grade()

import io.kotest.assertions.assertSoftly
import io.kotest.assertions.withClue
import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe


@Suppress("unused")
class GradeTest : FreeSpec({
    "grades between 0 and 39 inclusive should be Fail" {
        assertSoftly{

        withClue("Mark=0") { grade(0) shouldBe "Fail" }

        withClue("Mark=25") { grade(25) shouldBe "Fail" }

        withClue("Mark=39") { grade(39) shouldBe "Fail" }
        }

    }
    "grades between 40 and 69 inclusive should be Pass" {

        assertSoftly {
        withClue("Mark=40") { grade(40) shouldBe "Pass" }

        withClue("Mark=50") { grade(50) shouldBe "Pass" }

        withClue("Mark=69") { grade(69) shouldBe "Pass" }

        }

    }

    "grades between 70 and 100 inclusive should be Distinction" {

        assertSoftly {
        withClue("Mark=70") { grade(70) shouldBe "Distinction" }

        withClue("Mark=75") { grade(75) shouldBe "Distinction" }

        withClue("Mark=100") { grade(100) shouldBe "Distinction" }

        }

    }

    "grades below 0 should be ?" {
        
        assertSoftly {
        withClue("Mark=-1") { grade(-1) shouldBe "?" }

        withClue("Mark=-100") { grade(-100) shouldBe "?" }
        }
    }

    "grades above 100 should be ?" {

        assertSoftly {
        withClue("Mark=101") { grade(101) shouldBe "?" }

        withClue("Mark=200") { grade(200) shouldBe "?" }

        }

    }
           

})


