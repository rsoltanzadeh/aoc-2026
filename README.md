# Advent of Code 2026

Solutions in Clojure.

## Setup

Copy `config.example.edn` to `config.edn` and fill in the year, your adventofcode.com `session` cookie, and a User-Agent with your contact info (for example your email or repo URL), as [AoC's creator asks for automated requests](https://www.reddit.com/r/adventofcode/wiki/faqs/automation).

## Each day

1. Start a REPL.
2. In `src/aoc/fetch.clj`, evaluate `(new-day N)`.
3. Open `src/aoc/dayNN.clj` and load it. The input downloads to `inputs/`.
4. Solve `part1` and `part2`.

Inputs are git-ignored, since [AoC asks people not to publish them](https://adventofcode.com/about#faq_copying). `config.edn` holds your login cookie, so it's git-ignored too.
