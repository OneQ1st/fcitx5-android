/*
 * SPDX-License-Identifier: LGPL-2.1-or-later
 * SPDX-FileCopyrightText: Copyright 2021-2023 Fcitx5 for Android Contributors
 */
package org.fcitx.fcitx5.android.input.keyboard

import android.annotation.SuppressLint
import android.content.Context
import org.fcitx.fcitx5.android.R
import org.fcitx.fcitx5.android.data.theme.Theme
import org.fcitx.fcitx5.android.input.broadcast.ReturnKeyDrawableComponent
import org.fcitx.fcitx5.android.input.picker.PickerWindow
import org.fcitx.fcitx5.android.input.popup.PopupAction

@SuppressLint("ViewConstructor")
class NumberKeyboard(
    context: Context,
    theme: Theme,
) : BaseKeyboard(context, theme, Layout) {

    companion object {
        const val Name = "Number"

        // WeChat Input Method style numeric panel
        val Layout: List<List<KeyDef>> = listOf(
            listOf(
                NumPadKey("1", 0xffb1, 23f, 0.1f),
                NumPadKey("2", 0xffb2, 23f, 0.1f),
                NumPadKey("3", 0xffb3, 23f, 0.1f),
                NumPadKey("4", 0xffb4, 23f, 0.1f),
                NumPadKey("5", 0xffb5, 23f, 0.1f),
                NumPadKey("6", 0xffb6, 23f, 0.1f),
                NumPadKey("7", 0xffb7, 23f, 0.1f),
                NumPadKey("8", 0xffb8, 23f, 0.1f),
                NumPadKey("9", 0xffb9, 23f, 0.1f),
                NumPadKey("0", 0xffb0, 23f, 0.1f)
            ),
            listOf(
                SymbolKey("-", 0.1f),
                SymbolKey("/", 0.1f),
                SymbolKey(":", 0.1f),
                SymbolKey(";", 0.1f),
                SymbolKey("(", 0.1f),
                SymbolKey(")", 0.1f),
                SymbolKey("¥", 0.1f),
                SymbolKey("&", 0.1f),
                SymbolKey("@", 0.1f),
                SymbolKey("\"", 0.1f)
            ),
            listOf(
                LayoutSwitchKey("#+=", PickerWindow.Key.Symbol.name, 0.16f),
                SymbolKey(".", 0.1f),
                SymbolKey(",", 0.1f),
                SymbolKey("?", 0.1f),
                SymbolKey("!", 0.1f),
                SymbolKey("'", 0.1f),
                SymbolKey("、", 0.1f),
                BackspaceKey(0.24f)
            ),
            listOf(
                LayoutSwitchKey("ABC", TextKeyboard.Name, 0.17f),
                SpaceKey(),
                ReturnKey()
            )
        )
    }

    val backspace: ImageKeyView by lazy { findViewById(R.id.button_backspace) }
    val space: TextKeyView by lazy { findViewById(R.id.button_space) }
    val `return`: TextKeyView by lazy { findViewById(R.id.button_return) }

    override fun onReturnDrawableUpdate(returnDrawable: Int) {
        `return`.mainText.text =
            context.getString(ReturnKeyDrawableComponent.labelResForDrawable(returnDrawable))
    }

    @SuppressLint("MissingSuperCall")
    override fun onPopupAction(action: PopupAction) {
        // leave empty on purpose to disable popup in NumberKeyboard
    }

}