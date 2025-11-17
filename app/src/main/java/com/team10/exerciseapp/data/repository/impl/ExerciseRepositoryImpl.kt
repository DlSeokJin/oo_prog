package com.team10.exerciseapp.data.repository.impl

import com.team10.exerciseapp.data.model.Exercise
import com.team10.exerciseapp.data.model.ExerciseCategory
import com.team10.exerciseapp.data.model.Difficulty
import com.team10.exerciseapp.data.repository.ExerciseRepository
import kotlinx.coroutines.delay
import kotlin.collections.listOf

/**
 * 운동 데이터 저장소 구현체
 * 단일 책임 원칙(SRP): 운동 데이터 관리만 담당
 * 현재는 더미 데이터 사용, 추후 Room DB나 API로 교체 가능
 */
class ExerciseRepositoryImpl : ExerciseRepository {
    
    // 더미 데이터
    private val exercises = listOf(
        Exercise(1, "벤치프레스", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER), "가슴", "가슴 근육을 발달시키는 기본 운동", "", "💪"),
        Exercise(2, "스쿼트", ExerciseCategory.LEGS, listOf(Difficulty.BEGINNER), "하체", "하체 전체를 단련하는 운동", "", "🏋️"),
        Exercise(3, "데드리프트", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED), "등", "등과 하체를 동시에 단련", "", "💪"),
        Exercise(4, "레그 프레스", ExerciseCategory.LEGS, listOf(Difficulty.BEGINNER), "하체", "허벅지 근육 강화", "", "🦵"),
        Exercise(5, "런지", ExerciseCategory.LEGS, listOf(Difficulty.INTERMEDIATE), "하체", "균형감각과 하체 근력 향상", "", "🚶"),
        Exercise(6, "벤치", ExerciseCategory.LEGS, listOf(Difficulty.INTERMEDIATE), "하체", "하체 근력 강화", "", "🏋️"),
        Exercise(7, "숄더 프레스", ExerciseCategory.SHOULDERS, listOf(Difficulty.INTERMEDIATE), "어깨", "어깨 근육 발달", "", "💪"),
        Exercise(8, "바이셉 컬", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER), "팔", "이두근 강화", "", "💪"),

        //가슴
        Exercise(301, "체스트 프레스 머신", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER), "가슴", "가슴 근육 강화 (머신)", "", "💪"),
        Exercise(302, "인클라인 체스트 프레스 머신", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER), "가슴", "윗가슴 근육 강화 (머신)", "", "💪"),
        Exercise(303, "버터플라이 머신", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER), "가슴", "가슴 안쪽 근육 강화 (머신)", "", "💪"),
        Exercise(304, "벤치프레스", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER, Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴", "가슴, 삼두근, 어깨 근육 강화", "", "💪"),
        Exercise(305, "인클라인 벤치프레스", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER, Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴", "윗가슴 근육 강화", "", "💪"),
        Exercise(306, "펙덱 플라이", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER, Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴", "가슴 안쪽 근육 강화 (머신)", "", "💪"),
        Exercise(307, "플랫덤벨프레스", ExerciseCategory.CHEST, listOf(Difficulty.ADVANCED), "가슴", "가슴, 삼두근, 어깨 근육 강화 (덤벨)", "", "💪"),
        Exercise(308, "인클라인 덤벨프레스", ExerciseCategory.CHEST, listOf(Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴", "윗가슴 근육 강화 (덤벨)", "", "💪"),
        Exercise(309, "머신 딥", ExerciseCategory.CHEST, listOf(Difficulty.INTERMEDIATE), "가슴/삼두", "아랫가슴 및 삼두근 강화 (머신)", "", "💪"),
        Exercise(310, "덤벨 플라이", ExerciseCategory.CHEST, listOf(Difficulty.INTERMEDIATE), "가슴", "가슴 안쪽 근육 강화 (덤벨)", "", "💪"),
        Exercise(311, "덤벨 풀오버", ExerciseCategory.CHEST, listOf(Difficulty.BEGINNER), "가슴/광배", "가슴 및 광배근 강화", "", "💪"),
        Exercise(312, "딥", ExerciseCategory.CHEST, listOf(Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴/삼두", "아랫가슴 및 삼두근 강화 (프리웨이트)", "", "💪"),
        Exercise(313, "케이블 크로스 오버", ExerciseCategory.CHEST, listOf(Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "가슴", "가슴 안쪽 근육 강화 (케이블)", "", "💪"),

        //등
        Exercise(401, "풀업(턱걸이)", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "등", "등 상부 근육 및 광배근 강화 (프리웨이트)", "", "💪"),
        Exercise(402, "바벨 로우", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "등", "등 전체 두께 강화 (바벨)", "", "💪"),
        Exercise(403, "원 암 덤벨 로우", ExerciseCategory.BACK, listOf(Difficulty.INTERMEDIATE), "등", "등 두께 및 좌우 균형 강화 (덤벨)", "", "💪"),
        Exercise(404, "루마니안 데드리프트", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "등/하체", "척추 기립근 및 햄스트링 강화", "", "💪"),
        Exercise(405, "덤벨 풀오버", ExerciseCategory.BACK, listOf(Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "등/가슴", "광배근 및 가슴 스트레칭/강화 (덤벨)", "", "💪"),
        Exercise(406, "데드리프트", ExerciseCategory.FULL_BODY, listOf(Difficulty.ADVANCED), "전신", "전신 근육(등, 둔근, 하체) 강화 (바벨)", "", "💪"),
        Exercise(407, "랫 풀 다운", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED, Difficulty.BEGINNER), "등", "광배근 너비 강화 (머신/케이블)", "", "💪"),
        Exercise(408, "비하인드 넥 랫 풀 다운", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED, Difficulty.BEGINNER), "등", "광배근 너비 강화 (머신/케이블)", "", "💪"),
        Exercise(409, "시티드 케이블 로우", ExerciseCategory.BACK, listOf(Difficulty.BEGINNER), "등", "등 중앙 및 두께 강화 (케이블)", "", "💪"),
        Exercise(410, "언더그립 랫 풀 다운", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED), "등", "광배근 및 이두근 동원 (머신/케이블)", "", "💪"),
        Exercise(411, "T-bar 로우", ExerciseCategory.BACK, listOf(Difficulty.ADVANCED), "등", "등 중앙 및 두께 강화 (머신/바벨)", "", "💪"),

        // 이두
        Exercise(501, "바벨컬", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER, Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "이두근", "이두근 전체 강화 (바벨)", "", "💪"),
        Exercise(502, "덤벨컬", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER, Difficulty.ADVANCED), "이두근", "이두근 전체 강화 (덤벨)", "", "💪"),
        Exercise(503, "프리쳐 컬", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "이두근", "이두근 고립 및 최대 수축 유도", "", "💪"),
        Exercise(504, "해머컬", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER, Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "이두근/전완근", "이두근 장두 및 전완근 강화", "", "💪"),
        Exercise(505, "컨센트레이션 컬", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER), "이두근", "이두근 최대 고립 및 정점 수축", "", "💪"),
        Exercise(506, "인클라인 덤벨컬", ExerciseCategory.ARMS, listOf(Difficulty.INTERMEDIATE), "이두근", "이두근 장두 스트레칭 및 강화", "", "💪"),
        Exercise(507, "EZ 바 컬", ExerciseCategory.ARMS, listOf(Difficulty.INTERMEDIATE, Difficulty.ADVANCED), "이두근", "손목 부담을 줄인 바벨 컬", "", "💪"),
        Exercise(508, "케이블 컬", ExerciseCategory.ARMS, listOf(Difficulty.INTERMEDIATE), "이두근", "지속적인 장력을 이용한 이두근 강화", "", "💪"),

        //삼두
        Exercise(601, "라잉 트라이셉스 익스텐션", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "삼두근", "삼두근 장두 스트레칭 및 강화", "", "💪"),
        Exercise(602, "원 암 덤벨 익스텐션", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "삼두근", "삼두근 고립 및 좌우 균형 강화", "", "💪"),
        Exercise(603, "케이블 프레스 다운", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED), "삼두근", "삼두근 외측두 및 내측두 강화", "", "💪"),
        Exercise(604, "덤벨 킥백", ExerciseCategory.ARMS, listOf(Difficulty.BEGINNER), "삼두근", "삼두근 수축 및 외측두 강화", "", "💪"),
        Exercise(605, "오버헤드 익스텐션", ExerciseCategory.ARMS, listOf(Difficulty.INTERMEDIATE), "삼두근", "삼두근 장두 강화", "", "💪"),
        Exercise(606, "삼두 딥 / 벤치 딥", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED), "삼두근", "삼두근 및 가슴 하부 강화 (프리웨이트)", "", "💪"),
        Exercise(607, "오버헤드 케이블 익스텐션", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED), "삼두근", "삼두근 장두에 지속적인 장력 제공", "", "💪"),
        Exercise(608, "로우프 프레스 다운", ExerciseCategory.ARMS, listOf(Difficulty.INTERMEDIATE), "삼두근", "삼두근 외측두 및 내측두 강화", "", "💪"),
        Exercise(609, "내로우 그립 벤치프레스", ExerciseCategory.ARMS, listOf(Difficulty.ADVANCED), "삼두근/가슴", "삼두근 전체적인 매스 강화 (삼두 메인)", "", "💪"),

        //하체
        Exercise(701, "스쿼트", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "하체/둔근", "하체 전반적인 근육 및 근력 강화", "", "💪"),
        Exercise(702, "레그 프레스", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "하체/둔근", "대퇴사두근 및 둔근 강화 (머신)", "", "💪"),
        Exercise(703, "레그 익스텐션", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "대퇴사두근", "대퇴사두근 고립 및 강화 (머신)", "", "💪"),
        Exercise(704, "레그 컬", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "햄스트링", "햄스트링 고립 및 강화 (머신)", "", "💪"),
        Exercise(705, "런지", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "하체/둔근", "다리 근력 및 균형 감각 강화", "", "💪"),
        Exercise(706, "카프레이즈", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "종아리", "종아리 근육 강화", "", "💪"),
        Exercise(707, "스티프 레그 데드리프트", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED), "햄스트링/둔근", "햄스트링 및 둔근 강화", "", "💪"),
        Exercise(708, "핵 스쿼트", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "대퇴사두근", "대퇴사두근 고립 및 강화 (머신)", "", "💪"),
        Exercise(709, "원 레그 컬", ExerciseCategory.LEGS, listOf(Difficulty.ADVANCED), "햄스트링", "햄스트링 좌우 균형 및 고립 강화 (머신)", "", "💪"),

        //어깨
        Exercise(801, "밀리터리 프레스", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "어깨 전면/측면", "어깨 전면과 측면 강화 (프리웨이트)", "", "💪"),
        Exercise(802, "덤벨 숄더 프레스", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "어깨 전면/측면", "어깨 전면과 측면 강화 (덤벨)", "", "💪"),
        Exercise(803, "머신 숄더 프레스", ExerciseCategory.SHOULDERS, listOf(Difficulty.BEGINNER), "어깨 전면/측면", "어깨 전면과 측면 강화 (머신)", "", "💪"),
        Exercise(804, "덤벨 사이드 레터럴 레이즈", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "어깨 측면", "어깨 측면 삼각근 고립 강화", "", "💪"),
        Exercise(805, "벤트 오버 레터럴 레이즈", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "어깨 후면", "어깨 후면 삼각근 고립 강화", "", "💪"),
        Exercise(806, "바벨or덤벨 프론트 레이즈", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE, Difficulty.BEGINNER), "어깨 전면", "어깨 전면 삼각근 고립 강화", "", "💪"),
        Exercise(807, "업라이트 로우", ExerciseCategory.SHOULDERS, listOf(Difficulty.INTERMEDIATE), "어깨/승모근", "어깨 측면 및 승모근 강화", "", "💪"),
        Exercise(808, "비하인드 넥 프레스", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "어깨 전면/측면", "어깨 전면과 측면 강화 (바벨)", "", "💪"),
        Exercise(809, "원 암 사이드 레터럴 레이즈", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "어깨 측면", "어깨 측면 삼각근 고립 및 집중 강화", "", "💪"),
        Exercise(810, "케이블 프론트 레이즈", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "어깨 전면", "어깨 전면 삼각근에 지속적인 장력 제공", "", "💪"),
        Exercise(811, "리버스 펙덱 플라이", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED, Difficulty.INTERMEDIATE), "어깨 후면", "어깨 후면 삼각근 고립 강화 (머신)", "", "💪"),
        Exercise(812, "쉬러그", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED), "승모근", "승모근 상부 강화", "", "💪"),
        Exercise(813, "케이블 리어 델트 플라이", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED), "어깨 후면", "어깨 후면 삼각근 고립 강화 (케이블)", "", "💪"),
        Exercise(814, "덤벨 오버 벤치 플라이", ExerciseCategory.SHOULDERS, listOf(Difficulty.ADVANCED), "어깨 후면", "벤치에 엎드려 하는 후면 삼각근 강화", "", "💪"),
        )
    
    override suspend fun getAllExercises(): List<Exercise> {
        delay(100) // 네트워크 지연 시뮬레이션
        return exercises
    }
    
    override suspend fun getExercisesByCategory(category: ExerciseCategory): List<Exercise> {
        delay(100)
        return exercises.filter { it.category == category }
    }
    
    override suspend fun getExercisesByDifficulty(difficulty: Difficulty): List<Exercise> {
        delay(100)
        return exercises.filter { it.difficulty.contains(difficulty) }
    }
    
    override suspend fun searchExercises(query: String): List<Exercise> {
        delay(100)
        return exercises.filter { 
            it.name.contains(query, ignoreCase = true) ||
            it.targetMuscle.contains(query, ignoreCase = true)
        }
    }
    
    override suspend fun getExerciseById(id: Int): Exercise? {
        delay(100)
        return exercises.find { it.id == id }
    }
}
