package com.peko.android.androidtraining

import org.junit.Test
import org.junit.Assert.*

/**
 * let と apply の違いを学習するためのテストクラス
 */
class ScopeFunctionStudyTest {

    data class Person(
        var name: String = "",
        var age: Int = 0,
        var email: String = ""
    )

    @Test
    fun `let の基本的な使い方`() {
        // let: オブジェクトを it で参照し、ラムダの結果を返す
        val person = Person("太郎", 25, "taro@example.com")

        // letは戻り値を返す（ラムダの最後の式の結果）
        val message = person.let {
            println("名前: ${it.name}")
            println("年齢: ${it.age}")
            "処理完了: ${it.name}さんの情報" // これが戻り値になる
        }

        assertEquals("処理完了: 太郎さんの情報", message)
    }

    @Test
    fun `apply の基本的な使い方`() {
        // apply: オブジェクトを this で参照し、オブジェクト自身を返す
        val person = Person().apply {
            name = "花子"  // this.name と同じ（thisは省略可能）
            age = 30
            email = "hanako@example.com"
        }

        // applyはオブジェクト自身を返す
        assertEquals("花子", person.name)
        assertEquals(30, person.age)
        assertEquals("hanako@example.com", person.email)
    }

    @Test
    fun `let - null安全チェックに便利`() {
        val nullablePerson: Person? = Person("次郎", 28, "jiro@example.com")

        // letはnull安全な処理に最適
        val result = nullablePerson?.let {
            "${it.name}さんは${it.age}歳です"
        } ?: "データなし"

        assertEquals("次郎さんは28歳です", result)

        // nullの場合
        val nullPerson: Person? = null
        val nullResult = nullPerson?.let {
            "${it.name}さん"
        } ?: "データなし"

        assertEquals("データなし", nullResult)
    }

    @Test
    fun `apply - オブジェクト初期化に便利`() {
        // applyはオブジェクトの初期化とプロパティ設定に最適
        val person = Person().apply {
            name = "三郎"
            age = 35
            email = "saburo@example.com"
        }

        // applyの後もそのままオブジェクトが使える
        assertEquals("三郎", person.name)
    }

    @Test
    fun `let - 戻り値の変換`() {
        val person = Person("四郎", 40, "shiro@example.com")

        // letで異なる型に変換できる
        val ageString: String = person.let {
            "年齢: ${it.age}歳"
        }

        val isAdult: Boolean = person.let {
            it.age >= 20
        }

        assertEquals("年齢: 40歳", ageString)
        assertTrue(isAdult)
    }

    @Test
    fun `apply - メソッドチェーン`() {
        // applyはオブジェクト自身を返すのでメソッドチェーンに便利
        val person = Person()
            .apply {
                name = "五郎"
                age = 45
            }
            .apply {
                email = "goro@example.com"
            }

        assertEquals("五郎", person.name)
        assertEquals(45, person.age)
        assertEquals("goro@example.com", person.email)
    }

    @Test
    fun `let と apply の組み合わせ`() {
        val person: Person? = Person("六郎", 50, "rokuro@example.com")

        // letでnullチェック → applyで設定 → letで変換
        val result = person?.let {
            it.apply {
                age = age + 1  // 誕生日で年齢を増やす
            }
        }?.let {
            "${it.name}さんは${it.age}歳になりました"
        }

        assertEquals("六郎さんは51歳になりました", result)
    }

    @Test
    fun `letとapplyの使い分け - リストの例`() {
        val numbers = mutableListOf(1, 2, 3)

        // let: 戻り値を得たい場合
        val sum = numbers.let {
            it.add(4)
            it.sum()  // 合計値を返す
        }
        assertEquals(10, sum)

        // apply: オブジェクト自体を操作して返したい場合
        val modifiedList = mutableListOf(1, 2, 3).apply {
            add(4)
            add(5)
            // リスト自身が返される
        }
        assertEquals(listOf(1, 2, 3, 4, 5), modifiedList)
    }

    @Test
    fun `実践的な例 - データベースモデルの構築`() {
        // apply: 複雑なオブジェクトの初期化
        val person = Person().apply {
            name = "七郎"
            age = 55
            email = "shichiro@example.com"
        }

        // let: 初期化したオブジェクトを使って別の処理
        val saveResult = person.let { p ->
            // データベースに保存したと想定
            "保存成功: ${p.name} (ID: ${p.hashCode()})"
        }

        assertTrue(saveResult.contains("保存成功: 七郎"))
    }
}
