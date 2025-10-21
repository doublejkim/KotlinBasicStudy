package coroutine.lec09

import kotlinx.coroutines.delay

class UserProfileRepository {

    val userProfileMap: Map<Long, String> = mapOf(1L to "profile1", 2L to "profile2")


    suspend fun findProfile (userId: Long?, cont: Continuation) {

        delay(100L)

        val result = this.userProfileMap.get(userId)

        cont.resumeWith(result)

        //return this.userProfileMap.get(userId)
    }

}