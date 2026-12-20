class Solution {
    fun assignUmbrella(rain: IntArray): Array<String> {
        fun simulate(
            rain: List<Int>,
            answer: Array<String> = arrayOf(),
            aliceCount: Int = 0,
            bobCount: Int = 0,
        ): Array<String> {
            if (rain.isEmpty())
                return answer
            
            val aliceNeeds: Boolean =
                if (rain.size == 1)
                    false
                else
                    rain[0] == 1 && rain[1] == 1
            val bobNeeds: Boolean = rain[0] == 1

            return when {
                aliceNeeds && bobNeeds ->
                    if (aliceCount <= bobCount)
                        simulate(
                            rain.drop(1),
                            answer + "Alice",
                            aliceCount + 1,
                            bobCount,
                        )
                    else
                        simulate(
                            rain.drop(1),
                            answer + "Bob",
                            aliceCount,
                            bobCount + 1,
                        )
                aliceNeeds -> 
                        simulate(
                            rain.drop(1),
                            answer + "Alice",
                            aliceCount + 1,
                            bobCount,
                        )
                bobNeeds -> 
                        simulate(
                            rain.drop(1),
                            answer + "Bob",
                            aliceCount,
                            bobCount + 1,
                        )
                else ->
                        simulate(
                            rain.drop(1),
                            answer + "None",
                            aliceCount,
                            bobCount,
                        )
            }
        }
    
        return simulate(rain.toList())
    }
}
