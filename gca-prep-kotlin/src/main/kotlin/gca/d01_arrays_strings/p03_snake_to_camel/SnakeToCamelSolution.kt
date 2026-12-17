package gca.d01_arrays_strings.p03_snake_to_camel

/**
 * Domain 1 — P03 Reference Solutions: Snake Case to Lower Camel Case
 */
object SnakeToCamelSolution {

    /**
     * Practical approach: split by spaces, slice out leading/trailing underscores for each
     * token, and assemble the camelCase core with a StringBuilder.
     *
     * Time: O(N) | Space: O(N)
     */
    fun practical(text: String): String {
        if (text.isEmpty()) return ""
        val tokens = text.split(" ")
        val out = ArrayList<String>(tokens.size)
        for (token in tokens) {
            out.add(convertToken(token))
        }
        return out.joinToString(" ")
    }

    private fun convertToken(token: String): String {
        if (token.isEmpty()) return ""
        var left = 0
        while (left < token.length && token[left] == '_') left++
        if (left == token.length) return token

        var right = token.length - 1
        while (right >= left && token[right] == '_') right--

        val sb = StringBuilder(token.length)
        sb.append(token, 0, left)

        var capNext = false
        for (i in left..right) {
            val ch = token[i]
            if (ch == '_') {
                capNext = true
            } else if (capNext) {
                sb.append(ch.uppercaseChar())
                capNext = false
            } else {
                sb.append(ch)
            }
        }

        sb.append(token, right + 1, token.length)
        return sb.toString()
    }

    /**
     * Idiomatic Kotlin approach: `split` + `joinToString` + `replaceFirstChar`.
     * Very expressive, though creates intermediate substrings and split lists per token.
     *
     * Time: O(N) | Space: O(N)
     */
    fun idiomatic(text: String): String {
        if (text.isEmpty()) return ""
        return text.split(" ").joinToString(" ") { token ->
            val firstNon = token.indexOfFirst { it != '_' }
            if (firstNon == -1) return@joinToString token
            val lastNon = token.indexOfLast { it != '_' }
            val lead = token.substring(0, firstNon)
            val trail = token.substring(lastNon + 1)
            val parts = token.substring(firstNon, lastNon + 1).split('_').filter { it.isNotEmpty() }
            val camel = parts.mapIndexed { idx, part ->
                if (idx == 0) part else part.replaceFirstChar { it.uppercaseChar() }
            }.joinToString("")
            "$lead$camel$trail"
        }
    }

    /**
     * Optimal approach: single linear pass over `text` with zero intermediate token lists
     * or substring allocations, building the entire output directly in one `StringBuilder`.
     *
     * Time: O(N) | Space: O(N)
     */
    fun optimal(text: String): String {
        val n = text.length
        if (n == 0) return ""
        val sb = StringBuilder(n)

        var i = 0
        while (i < n) {
            if (text[i] == ' ') {
                sb.append(' ')
                i++
                continue
            }
            var end = i
            while (end < n && text[end] != ' ') end++

            var left = i
            while (left < end && text[left] == '_') left++
            if (left == end) {
                sb.append(text, i, end)
            } else {
                var right = end - 1
                while (right >= left && text[right] == '_') right--

                sb.append(text, i, left)
                var capNext = false
                for (k in left..right) {
                    val ch = text[k]
                    if (ch == '_') {
                        capNext = true
                    } else if (capNext) {
                        sb.append(ch.uppercaseChar())
                        capNext = false
                    } else {
                        sb.append(ch)
                    }
                }
                sb.append(text, right + 1, end)
            }
            i = end
        }
        return sb.toString()
    }
}
