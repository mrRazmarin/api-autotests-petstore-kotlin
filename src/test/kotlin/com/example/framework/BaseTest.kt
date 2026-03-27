package com.example.framework

import com.example.framework.utils.extension.RunnerExtension
import com.example.framework.utils.extension.TestSuiteExtension
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(RunnerExtension::class, TestSuiteExtension::class)
abstract class BaseTest