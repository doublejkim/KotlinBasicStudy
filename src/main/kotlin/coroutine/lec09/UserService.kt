package coroutine.lec09

suspend fun main() {
    val userService = UserService()

    val findUser = userService.findUser(1L, null)
    println(findUser)
}

interface Continuation {
    suspend fun resumeWith(data: Any?)
}

class UserService {

    private val userProfileRepository = UserProfileRepository()
    private val userImageRepository = UserImageRepository()

    private abstract class FindUserContinuation() : Continuation {
        var label = 0
        var profile: String? = null
        var image: String? = null
    }

    suspend fun findUser(userId: Long, cont: Continuation?): UserDto {

        val sm = cont as? FindUserContinuation ?: object : FindUserContinuation() {

            override suspend fun resumeWith(data: Any?) {
                when (label) {
                    0 -> {
                        profile = data as String
                        label = 1
                    }
                    1 -> {
                        image = data as String
                        label = 2
                    }
                }
                findUser(userId, this)
            }
        }

        when (sm.label) {
            0 -> {
                println("프로필을 가져오겠습니다")
                val profile = userProfileRepository.findProfile(userId, sm)
            }
            1 -> {
                println("이미지를 가져오겠습니다")
                val image = userImageRepository.findImage(sm.profile!!, sm)
            }
        }
        return UserDto(sm.profile!!, sm.image!!)


    }


}