package hilmanzamannaw.belajarandroiddasar

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    var mainActivityScenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testSayHello() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val name = "hilman"

        onView(withId(R.id.editName))
            .perform(typeText(name))

        onView(withId(R.id.btnSayHello))
            .perform(click())

        onView(withId(R.id.textResult))
            .check(
                matches(
                    withText(
                        context.getString(R.string.message_hello, name)
                    )
                )
            )
    }
}
