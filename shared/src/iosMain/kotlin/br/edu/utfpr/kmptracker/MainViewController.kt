package br.edu.utfpr.kmptracker

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

/** Chamada pelo ContentView.swift do projeto iosApp, depois de o Swift iniciar o Koin. */
fun MainViewController(): UIViewController = ComposeUIViewController { App() }
