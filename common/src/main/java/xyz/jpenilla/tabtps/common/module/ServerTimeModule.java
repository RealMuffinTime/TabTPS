/*
 * This file is part of TabTPS, licensed under the MIT License.
 *
 * Copyright (c) 2020-2024 Jason Penilla
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package xyz.jpenilla.tabtps.common.module;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.LinearComponents;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.tabtps.common.Messages;
import xyz.jpenilla.tabtps.common.TabTPS;
import xyz.jpenilla.tabtps.common.config.Theme;

public final class ServerTimeModule extends AbstractModule {
  public ServerTimeModule(
    final @NonNull TabTPS tabTPS,
    final @NonNull Theme theme
  ) {
    super(tabTPS, theme);
  }

  @Override
  public @NonNull Component label() {
    return Messages.LABEL_SERVER_TIME.styled(this.theme.colorScheme().text());
  }

  @Override
  public @NotNull Component display() {
    int serverTime = this.tabTPS.platform().serverTime();
    int hours = (serverTime / 1000) + 6;
    if (hours >= 24) {
      hours -= 24;
    }
    int minutes = (int) ((serverTime % 1000) / (1000 / 60.0));
    return LinearComponents.linear(
      Component.text(String.format("%02d", hours), this.theme.colorScheme().goodPerformance()),
      Component.text(":", this.theme.colorScheme().textSecondary()),
      Component.text(String.format("%02d", minutes), this.theme.colorScheme().goodPerformance())
    );
  }
}
