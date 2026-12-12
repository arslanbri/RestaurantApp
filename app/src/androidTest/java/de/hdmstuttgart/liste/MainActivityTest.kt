import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.rule.ActivityTestRule
import de.hdmstuttgart.liste.DetailActivity.DetailActivity
import de.hdmstuttgart.liste.Main.MainActivity
import de.hdmstuttgart.liste.R
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class MainActivityTest {

    @get:Rule
    var activityRule: ActivityTestRule<MainActivity> = ActivityTestRule(MainActivity::class.java)

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun teardown() {
        Intents.release()
    }

    @Test
    fun testItemClickOpensDetailActivity() {
        onView(withId(R.id.foodRecyclerView))
            .perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(0, click()))
        Intents.intended(hasComponent(DetailActivity::class.java.name))
    }

    @Test
    fun testAddItemToCart() {
        onView(withId(R.id.foodRecyclerView))
            .perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(0, click()))
        onView(withId(R.id.incrementButton)).perform(scrollTo(), click())
        onView(withId(R.id.cartButton)).perform(scrollTo(), click())

        onView(withId(R.id.cartToolbarButton)).perform(click())
        onView(withId(R.id.cartRecyclerView))
            .check(matches(hasDescendant(withText("Rindfleisch"))))
    }

    @Test
    fun testRecyclerViewDisplayed() {
        onView(withId(R.id.foodRecyclerView))
            .check(matches(isDisplayed()))
    }
}