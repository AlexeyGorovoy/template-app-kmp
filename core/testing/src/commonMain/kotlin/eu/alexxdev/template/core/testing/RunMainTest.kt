package eu.alexxdev.template.core.testing

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestResult
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

/**
 * `runTest` with `Dispatchers.Main` swapped for a test dispatcher, so code using
 * `viewModelScope` runs. Replaces a JUnit `MainDispatcherRule`: rules are a JUnit
 * feature, and `commonTest` has only `kotlin.test`.
 */
@OptIn(ExperimentalCoroutinesApi::class)
fun runMainTest(testBody: suspend TestScope.() -> Unit): TestResult = runTest {
    Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
    try {
        testBody()
    } finally {
        Dispatchers.resetMain()
    }
}
