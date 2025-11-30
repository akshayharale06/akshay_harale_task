package com.example.holdingsapp.presentation.viewmodel

import com.example.holdingsapp.domain.model.Holding
import com.example.holdingsapp.domain.usecase.GetHoldingsUseCase
import com.example.holdingsapp.domain.usecase.RefreshHoldingsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import org.mockito.kotlin.doAnswer

class HoldingsViewModelTest {

    @Mock
    private lateinit var getHoldingsUseCase: GetHoldingsUseCase

    @Mock
    private lateinit var refreshHoldingsUseCase: RefreshHoldingsUseCase

    private lateinit var viewModel: HoldingsViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test initial state`() = runTest(testDispatcher) {
        whenever(getHoldingsUseCase()).thenReturn(flowOf(emptyList()))
        // Mock suspend function using doAnswer
        doAnswer { }.`when`(refreshHoldingsUseCase).invoke()

        viewModel = HoldingsViewModel(getHoldingsUseCase, refreshHoldingsUseCase)
        
        // Advance the dispatcher to let the init block coroutines complete
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assert(state.holdings.isEmpty())
    }

    @Test
    fun `test toggle summary expanded`() = runTest(testDispatcher) {
        whenever(getHoldingsUseCase()).thenReturn(flowOf(emptyList()))
        // Mock suspend function using doAnswer
        doAnswer { }.`when`(refreshHoldingsUseCase).invoke()

        viewModel = HoldingsViewModel(getHoldingsUseCase, refreshHoldingsUseCase)
        
        // Advance the dispatcher to let the init block coroutines complete
        advanceUntilIdle()

        val initialExpanded = viewModel.uiState.value.isSummaryExpanded
        viewModel.toggleSummaryExpanded()
        val afterToggle = viewModel.uiState.value.isSummaryExpanded

        assert(initialExpanded != afterToggle)
    }
}

