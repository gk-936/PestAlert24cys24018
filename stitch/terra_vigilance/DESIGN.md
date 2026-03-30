# Design System Specification: Editorial Agriculture

## 1. Overview & Creative North Star
**The Creative North Star: "The Digital Agronomist"**

This design system rejects the "utilitarian spreadsheet" aesthetic common in agricultural software. Instead, it adopts a **High-End Editorial** approach. We treat crop data, pest alerts, and soil metrics with the same typographic dignity as a premium scientific journal.

The system breaks the "template" look through **Intentional Asymmetry** and **Tonal Depth**. By moving away from rigid, boxed grids and embracing expansive white space, we create a layout that breathes. This isn't just an app; it’s a high-contrast, professional tool designed for clarity in the field, under direct sunlight, and across linguistic barriers (English & Tamil).

---

## 2. Colors & Tonal Architecture
We utilize a sophisticated palette that mirrors the vitality of the emerald canopy and the stability of the earth.

### The "No-Line" Rule
**Explicit Instruction:** Designers are prohibited from using 1px solid borders for sectioning. Boundaries must be defined solely through background color shifts.
*   **The Logic:** Physical lines create visual noise. To separate a "Pest Report" from a "Weather Update," place the `surface-container-low` (#f3f3f4) card against the `surface` (#f9f9f9) background.

### Surface Hierarchy & Nesting
Treat the UI as a series of stacked sheets of fine, organic paper.
*   **Level 0 (Base):** `surface` (#f9f9f9) - The canvas.
*   **Level 1 (Sections):** `surface-container-low` (#f3f3f4) - Primary content groupings.
*   **Level 2 (Interactive Cards):** `surface-container-lowest` (#ffffff) - High-priority touch targets.

### The "Glass & Signature Texture" Rule
To elevate the experience, use **Glassmorphism** for floating action bars or navigation. 
*   **Formula:** `surface` at 80% opacity + 20px Backdrop Blur.
*   **Signature Gradient:** Use a subtle linear gradient (135°) from `primary` (#0d631b) to `primary-container` (#2e7d32) for Hero CTAs to give them a "living" depth.

---

## 3. Typography: The Editorial Voice
We use two distinct typefaces to balance authority with readability.

*   **Display & Headlines (Lexend):** A geometric sans-serif chosen for its exceptional legibility and modern, wide stance. It commands attention for critical alerts.
*   **Body & Titles (Public Sans):** A high-performance typeface derived from US Government standards—perfect for long-form agricultural guidance and multilingual support (English/Tamil).

**Multilingual Balance:**
When rendering **Tamil**, increase the `line-height` by 15% compared to English to accommodate the taller character heights and ensure the "Editorial" breathing room is maintained.

---

## 4. Elevation & Depth: Tonal Layering
Traditional shadows are heavy; we prefer **Ambient Lift**.

*   **The Layering Principle:** Place a `primary-fixed` (#a3f69c) highlight behind a `primary` (#0d631b) element to create a "glow" rather than a shadow.
*   **Ambient Shadows:** Use only for high-priority floating elements (e.g., FABs). 
    *   *Value:* `0px 12px 32px rgba(26, 28, 28, 0.06)` (A tinted, ultra-diffused shadow using `on-surface`).
*   **The "Ghost Border" Fallback:** If a divider is functionally required for accessibility, use `outline-variant` (#bfcaba) at **15% opacity**. Never 100%.

---

## 5. Components & Interface Patterns

### Buttons (The "Earth & Leaf" Pattern)
*   **Primary:** Solid `primary` (#0d631b) with `on-primary` (#ffffff) text. Use `lg` (0.5rem) roundedness for a sturdy, trustworthy feel.
*   **Secondary:** `secondary-container` (#fed3c7) background with `on-secondary-container` (#795950) text. No border.
*   **Tertiary:** Text-only in `primary` (#0d631b), bold weight, with a `3.5` (1.2rem) touch target padding.

### Input Fields (The "Field Entry")
*   **Style:** Background-filled using `surface-container-high` (#e8e8e8). 
*   **Active State:** No thick border; instead, a 2px bottom-bar in `primary` (#0d631b).
*   **Accessibility:** Labels must remain in `title-sm` even when shrunk to ensure readability for users in rural environments.

### Cards & Lists (The "Non-Grid")
*   **Rule:** Forbid the use of divider lines between list items.
*   **Separation:** Use `1.5` (0.5rem) of vertical whitespace and a subtle shift to `surface-container-highest` (#e2e2e2) on hover/tap.
*   **Pest Alert Card:** Use `tertiary-container` (#b14b6f) for high-urgency alerts, providing a stark contrast against the green/brown nature palette.

### Specialized Component: The "Growth Timeline"
A vertical progress indicator using `primary-fixed` (#a3f69c) for past stages and a pulsed `primary` (#0d631b) for the current stage. This replaces standard "Step" components with a more organic, chronological flow.

---

## 6. Do's and Don'ts

### Do
*   **DO** use large touch targets (minimum 48dp) for all interactive elements to support use by farmers wearing gloves or in motion.
*   **DO** use "Asymmetric Padding." For example, give the left side of a container more padding than the right to create a sophisticated, editorial "ragged" look.
*   **DO** prioritize Tamil script clarity. Use `headline-sm` for Tamil sub-headers where English might use `title-lg`.

### Don't
*   **DON'T** use pure black (#000000). Use `on-surface` (#1a1c1c) for high-contrast text to reduce eye strain in high-brightness environments.
*   **DON'T** use 1px borders. If you feel the need to "box" something, your background color contrast isn't strong enough. Adjust the `surface-container` tier instead.
*   **DON'T** use standard Material 2 shadows. They feel "digital" and "cheap." Use our Ambient Lift or Tonal Layering.

---

## 7. Accessibility Foundation
This system is built for **WCAG 2.1 AA compliance** at a minimum. 
*   **Contrast:** The `primary` on `surface` ratio exceeds 7:1.
*   **Haptics:** Every pest alert must be accompanied by a unique haptic pattern (Double vibration for "Critical," single for "Warning") to ensure accessibility for visually impaired users in the field.