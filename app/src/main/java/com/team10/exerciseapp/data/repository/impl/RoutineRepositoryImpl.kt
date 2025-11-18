package com.team10.exerciseapp.data.repository.impl

import com.team10.exerciseapp.data.model.*
import com.team10.exerciseapp.data.repository.ExerciseRepository
import com.team10.exerciseapp.data.repository.RoutineRepository
import kotlinx.coroutines.delay

/**
 * 운동 루틴 저장소 구현체
 * 단일 책임 원칙(SRP): 루틴 데이터 관리만 담당
 */
class RoutineRepositoryImpl(private val exerciseRepository: ExerciseRepository) : RoutineRepository {

    private var routines: List<WorkoutRoutine>? = null

    private suspend fun ensureInitialized() { //이미 초기화 시 아무것도 x
        if (routines != null) {
            return
        }


        val allExercises = exerciseRepository.getAllExercises()

        //가슴
        val beginnerChestExercises = allExercises.filter {
            it.category == ExerciseCategory.CHEST && it.difficulty.contains(Difficulty.BEGINNER)
        }
        val intermediateChestExercises = allExercises.filter {
            it.category == ExerciseCategory.CHEST && it.difficulty.contains(Difficulty.INTERMEDIATE)
        }
        val advancedChestExercises = allExercises.filter {
            it.category == ExerciseCategory.CHEST && it.difficulty.contains(Difficulty.ADVANCED)
        }

        //등
        val beginnerBackExercises = allExercises.filter {
            it.category == ExerciseCategory.BACK && it.difficulty.contains(Difficulty.BEGINNER)
        }
        val intermediateBackExercises = allExercises.filter {
            it.category == ExerciseCategory.BACK && it.difficulty.contains(Difficulty.INTERMEDIATE)
        }
        val advancedBackExercises = allExercises.filter {
            it.category == ExerciseCategory.BACK && it.difficulty.contains(Difficulty.ADVANCED)
        }

        //팔 (이두 + 삼두)
        val beginnerArmsExercises = allExercises.filter {
            it.category == ExerciseCategory.ARMS && it.difficulty.contains(Difficulty.BEGINNER)
        }
        val intermediateArmsExercises = allExercises.filter {
            it.category == ExerciseCategory.ARMS && it.difficulty.contains(Difficulty.INTERMEDIATE)
        }
        val advancedArmsExercises = allExercises.filter {
            it.category == ExerciseCategory.ARMS && it.difficulty.contains(Difficulty.ADVANCED)
        }

        //하체
        val beginnerLegsExercises = allExercises.filter {
            it.category == ExerciseCategory.LEGS && it.difficulty.contains(Difficulty.BEGINNER)
        }
        val intermediateLegsExercises = allExercises.filter {
            it.category == ExerciseCategory.LEGS && it.difficulty.contains(Difficulty.INTERMEDIATE)
        }
        val advancedLegsExercises = allExercises.filter {
            it.category == ExerciseCategory.LEGS && it.difficulty.contains(Difficulty.ADVANCED)
        }

        //어깨
        val beginnerShouldersExercises = allExercises.filter {
            it.category == ExerciseCategory.SHOULDERS && it.difficulty.contains(Difficulty.BEGINNER)
        }
        val intermediateShouldersExercises = allExercises.filter {
            it.category == ExerciseCategory.SHOULDERS && it.difficulty.contains(Difficulty.INTERMEDIATE)
        }
        val advancedShouldersExercises = allExercises.filter {
            it.category == ExerciseCategory.SHOULDERS && it.difficulty.contains(Difficulty.ADVANCED)
        }

        routines = listOf(
            WorkoutRoutine(
                id = 1,
                name = "초급자용 가슴 루틴",
                description = "가슴 근육 발달을 위한 기본 프로그램입니다.",
                difficulty = Difficulty.BEGINNER,
                exercises = beginnerChestExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 2,
                name = "중급자용 가슴 루틴",
                description = "가슴 근육 발달을 위한 약간 심화 프로그램입니다.",
                difficulty = Difficulty.INTERMEDIATE,
                exercises = intermediateChestExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 3,
                name = "상급자용 가슴 루틴",
                description = "가슴 근육 발달을 위한 심화 프로그램입니다.",
                difficulty = Difficulty.ADVANCED,
                exercises = advancedChestExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 4,
                name = "초급자용 등 루틴",
                description = "등 근육 발달을 위한 기본 프로그램입니다.",
                difficulty = Difficulty.BEGINNER,
                exercises = beginnerBackExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 5,
                name = "중급자용 등 루틴",
                description = "등 근육 발달을 위한 약간 심화 프로그램입니다.",
                difficulty = Difficulty.INTERMEDIATE,
                exercises = intermediateBackExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 6,
                name = "상급자용 등 루틴",
                description = "등 근육 발달을 위한 심화 프로그램입니다.",
                difficulty = Difficulty.ADVANCED,
                exercises = advancedBackExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 7,
                name = "초급자용 팔 루틴",
                description = "팔 근육 발달을 위한 기본 프로그램입니다.",
                difficulty = Difficulty.BEGINNER,
                exercises = beginnerArmsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 8,
                name = "중급자용 팔 루틴",
                description = "팔 근육 발달을 위한 약간 심화 프로그램입니다.",
                difficulty = Difficulty.INTERMEDIATE,
                exercises = intermediateArmsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 9,
                name = "상급자용 팔 루틴",
                description = "팔 근육 발달을 위한 심화 프로그램입니다.",
                difficulty = Difficulty.ADVANCED,
                exercises = advancedArmsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 10,
                name = "초급자용 하체 루틴",
                description = "하체 근육 발달을 위한 기본 프로그램입니다.",
                difficulty = Difficulty.BEGINNER,
                exercises = beginnerLegsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 11,
                name = "중급자용 하체 루틴",
                description = "하체 근육 발달을 위한 약간 심화 프로그램입니다.",
                difficulty = Difficulty.INTERMEDIATE,
                exercises = intermediateLegsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 12,
                name = "상급자용 하체 루틴",
                description = "하체 근육 발달을 위한 심화 프로그램입니다.",
                difficulty = Difficulty.ADVANCED,
                exercises = advancedLegsExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 13,
                name = "초급자용 어깨 루틴",
                description = "어깨 근육 발달을 위한 기본 프로그램입니다.",
                difficulty = Difficulty.BEGINNER,
                exercises = beginnerShouldersExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 14,
                name = "중급자용 어깨 루틴",
                description = "어깨 근육 발달을 위한 약간 심화 프로그램입니다.",
                difficulty = Difficulty.INTERMEDIATE,
                exercises = intermediateShouldersExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
            WorkoutRoutine(
                id = 15,
                name = "상급자용 어깨 루틴",
                description = "어깨 근육 발달을 위한 심화 프로그램입니다.",
                difficulty = Difficulty.ADVANCED,
                exercises = advancedShouldersExercises,
                targetSets = 3,
                targetReps = 12,
                estimatedDuration = 45,
                participantCount = 12345,
                rating = 4.7f
                ),
        )
    }



    override suspend fun getAllRoutines(): List<WorkoutRoutine> {
        ensureInitialized()
        return routines!!
    }

    override suspend fun getRoutinesByDifficulty(difficulty: Difficulty): List<WorkoutRoutine> {
        ensureInitialized()
        return routines!!.filter { it.difficulty == difficulty }
    }

    override suspend fun getRoutineById(id: Int): WorkoutRoutine? {
        ensureInitialized()
        return routines!!.find { it.id == id }
    }

    override suspend fun getRoutineDays(routineId: Int): List<RoutineDay> {
        ensureInitialized()
        return emptyList()
    }


}
