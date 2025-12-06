//// зад 1
//fun main() {
//    greetPlayer()
//    greetPlayer()
//}
//
//fun greetPlayer() {
//    println("Добро пожаловать в игру!")
//}
//
//// зад 2
//fun main() {
//    showChatMessage(text = "Привет, рыцарь!")
//    showChatMessage(text = "Враг приближается!")
//}
//
//fun showChatMessage(text: String) {
//    println(text)
//}
//
//fun main() {
//    showPlayerStats(name = "Aragon", health = 100)
//    showPlayerStats(name = "Legolas", health = 85)
//}
//
//fun showPlayerStats(name: String, health: Int) {
//    println("Игрок: $name | Здоровье: $health HP")
//}
//
//// зад 3
//fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
//    println("Имя: $name | Уровень: $level | Класс: $classType")
//}
//
//fun main() {
//    createCharacter(name = "Арагорн", level = 10, classType = "Рыцарь")
//    createCharacter(name = "Легопас", level = 5)
//    createCharacter(name = "Гэндальф")
//}
//
//// зад 4
//fun createItem(name: String, price: Int, isMagic: Boolean = false) {
//    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
//}
//
//fun main() {
//    createItem(name = "Меч", price = 50)
//    createItem(price = 200, name = "Зелье")
//    createItem(name = "Посох", isMagic = true, price = 150)
//}
//
//fun upgradeWeapon(weapon: MutableList<String>) {
//    weapon.add("Улучшение +1")
//}
//
//fun main() {
//    val sword = mutableListOf("Меч")
//    upgradeWeapon(weapon = sword)
//    println(sword)
//}
//
//// зад 5
//fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
//    return (baseDamage * multiplier).toInt()
//}
//
//fun main() {
//    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
//    println("Нанесён урон: $damage HP")
//}
//
//// зад 6
//fun showWarning(message: String): Unit {
//    println("ВНИМАНИЕ: $message")
//}
//
//fun main() {
//    showWarning("Низкий уровень здоровья!")
//}
//
//// зад 7
//fun isPlayerAlive(health: Int): Boolean = health > 0
//
//fun main() {
//    println(isPlayerAlive(health = 10))
//    println(isPlayerAlive(health = 0))
//}
//
//// зад 8
//fun sum(a: Int, b: Int): Int {
//    return a + b
//}
//
//fun sum(a: Double, b: Double): Double {
//    return a + b
//}
//
//fun sum(a: Int, b: Int, c: Int): Int {
//    return a + b + c
//}
//
//fun sum(a: Int, b: Double): Double {
//    return a + b
//}
//
//fun sum(a: Double, b: Int): Double {
//    return a + b
//}
//
//fun main() {
//    val a = sum(a = 1, b = 2)
//    val b = sum(a = 1.5, b = 2.5)
//    val c = sum(a = 1, b = 2, c = 3)
//    val d = sum(a = 2, b = 1.5)
//    val e = sum(a = 1.5, b = 2)
//}
//
//fun attack() {
//    println("Атака по воздуху!")
//}
//
//fun attack(enemy: String) {
//    println("Атакован $enemy!")
//}
//
//fun attack(enemy: String, damage: Int) {
//    println("Атакован $enemy с уроном $damage HP!")
//}
//
//fun main() {
//    attack()
//    attack(enemy = "Гоблин")
//    attack(enemy = "Дракон", damage = 50)
//}
//
//fun attack(target: String) {
//    println("Атакован $target!")
//}
//
//fun attack(targetId: Int) {
//    println("Атакован враг с ID $targetId!")
//}
//
//fun main() {
//    attack(target = "Орк")
//    attack(targetId = 1001)
//}
//
//fun usePotion(name: String, power: Int) {
//    println("Использовано $name (+$power HP)")
//}
//
//fun usePotion(power: Int, name: String) {
//    println("Использовано $name (+$power MP)")
//}
//
//fun main() {
//    usePotion(name = "Лечебное", power = 50)
//    usePotion(power = 30, name = "Магическое")
//}
//
//// зад 9
//val greet = fun(name: String) {
//    println("Привет, $name!")
//}
//
//fun main() {
//    greet("Игрок")
//}
//
//fun main() {
//    val sum = fun(x: Int, y: Int): Int = x + y
//    println(sum(10,15))
//}
//
//fun main() {
//    val sum = fun(a: Int, b: Int): Int {
//        return a + b
//    }
//    println(sum(10, 15))
//}
//
//// зад 10
//fun main() {
//    val hello = { println("Hello Kotlin") }
//    hello()
//    hello()
//}
//
//val hello: ()->Unit = { println("Hello Kotlin") }
//
//val attack = { enemy: String -> println("Атакован $enemy!") }
//
//fun main() {
//    attack("Гоблин")
//}
//
//val calculateDamage = { base: Int, multiplier: Double ->
//    (base * multiplier).toInt()
//}
//
//fun main() {
//    println("Урон: ${calculateDamage(10, 1.5)}")
//}
//
//val sum1 = fun(x: Int, y: Int): Int {
//    return x + y
//}
//
//val sum2 = fun(x: Int, y: Int): Int = x + y
//
//val sum3 = { x: Int, y: Int -> x + y }
//
//val sum4: (Int, Int) -> Int = { x, y -> x + y }
//
//val numbers = listOf(1, 2, 3)
//val doubled = numbers.map { it * 2 }
//
//val numbers2 = listOf(1, 2, 3, 4, 34, 56, 67, 89, 10, 23)
//val doubled2 = numbers.filter { it % 2 == 0 }
//
//// зад 11
//fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
//    println("Новое здоровье: ${effect(health)}!")
//}
//
//fun main() {
//    applyEffect { it + 20 }
//    applyEffect { it - 50 }
//}
//
//fun onEvent(eventType: String, action: (String) -> Unit) {
//    println("Событие: $eventType")
//    action(eventType)
//}
//
//fun main() {
//    onEvent(eventType = "Дождь") {
//        println("Игрок получает эффект 'Мокрый'")
//    }
//}
//
//// зад 12
//fun createCounter(): () -> Int {
//    var count = 0
//    return { ++count }
//}
//
//fun main() {
//    val kills = createCounter()
//    println(kills())
//    println(kills())
//}
//
//// зад 13
//fun printBoard(board: Array<Array<Char>>) {
//    println("  0 1 2")
//    for (i in board.indices) {
//        print("$i ")
//        println(board[i].joinToString(" | ") { if (it == ' ') "_" else it.toString() })
//    }
//    println()
//}
//
//fun main() {
//    val board = Array(3) { Array(3) { ' ' } }
//    printBoard(board)
//}
//
//fun main() {
//    val board = Array(3) { Array(3) { ' ' } }
//    var currentPlayer = 'X'
//
//    println("Крестики-нолики: Ты (X) против Компьютера (O)")
//    printBoard(board)
//
//    println("Твой ход! Введите строку и столбец (0, 1 или 2):")
//    val row = readln().toInt()
//    val col = readln().toInt()
//
//    if (row !in 0..2 || col !in 0..2) {
//        println("Неверные координаты. Должны быть 0, 1 или 2.")
//        return
//    }
//
//    if (board[row][col] != ' ') {
//        println("Ячейка уже занята. Попробуй снова.")
//        return
//    }
//
//    board[row][col] = currentPlayer
//    printBoard(board)
//}
//
//fun checkWin(board: Array<Array<Char>>, player: Char): Boolean {
//    for (i in 0..2) {
//        if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
//            return true
//        }
//        if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
//            return true
//        }
//    }
//
//    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
//        return true
//    }
//    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
//        return true
//    }
//
//    return false
//}
//
//import kotlin.random.Random
//
//fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
//    val emptyCells = mutableListOf<Pair<Int, Int>>()
//    for (i in 0..2) {
//        for (j in 0..2) {
//            if (board[i][j] == ' ') {
//                emptyCells.add(Pair(i, j))
//            }
//        }
//    }
//    return emptyCells[Random.nextInt(emptyCells.size)]
//}
//
//fun main() {
//    val board = Array(3) { Array(3) { ' ' } }
//    var currentPlayer = 'X'
//    var moves = 0
//
//    println("Крестики-нолики: Ты (X) против Компьютера (O)")
//    printBoard(board)
//
//    while (true) {
//        if (currentPlayer == 'X') {
//            println("Твой ход! Введите строку и столбец (0, 1 или 2):")
//            val row = readln().toInt()
//            val col = readln().toInt()
//
//            if (row !in 0..2 || col !in 0..2) {
//                println("Неверные координаты. Повторите попытку.")
//                continue
//            }
//            if (board[row][col] != ' ') {
//                println("Ячейка уже занята. Попробуй снова.")
//                continue
//            }
//            board[row][col] = currentPlayer
//        } else {
//            println("Ход компьютера:")
//            val (row, col) = getComputerMove(board)
//            println("Компьютер выбрал: $row $col")
//            board[row][col] = currentPlayer
//        }
//
//        moves++
//        printBoard(board)
//
//        if (checkWin(board, currentPlayer)) {
//            println(if (currentPlayer == 'X') "Ты победил!" else "Компьютер победил!")
//            break
//        } else if (moves == 9) {
//            println("Ничья!")
//            break
//        }
//        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
//    }
//
//    println("Игра окончена.")
//}
//
//// зад 14
//fun getGameChoice(optionsParam: Array<String>): String {
//    return optionsParam[Random.nextInt(optionsParam.size)]
//}
//
//fun getUserChoice(optionsParam: Array<String>): String {
//    var isValidChoice = false
//    var userChoice = ""
//    while (!isValidChoice) {
//        print("Пожалуйста введите одно из следующих значений: ")
//        for (item in optionsParam) print(" $item")
//        println()
//        val userInput = readLine()
//        if (userInput != null && userInput in optionsParam) {
//            isValidChoice = true
//            userChoice = userInput
//        }
//        if (!isValidChoice) println("Неверный ввод.")
//    }
//    return userChoice
//}
//
//fun printResult(userChoice: String, gameChoice: String) {
//    val result: String
//    if (userChoice == gameChoice) {
//        result = "Ничья!"
//    } else if ((userChoice == "Камень" && gameChoice == "Ножницы") ||
//        (userChoice == "Бумага" && gameChoice == "Камень") ||
//        (userChoice == "Ножницы" && gameChoice == "Бумага")) {
//        result = "Вы победили!"
//    } else {
//        result = "Вы проиграли!"
//    }
//    println("Ваш выбор $userChoice. Я выбираю $gameChoice. $result")
//}
//
//fun main() {
//    val options = arrayOf("Камень", "Бумага", "Ножницы")
//    val gameChoice = getGameChoice(optionsParam = options)
//    val userChoice = getUserChoice(optionsParam = options)
//    printResult(userChoice, gameChoice)
//}

//самостоялка
//
//fun main() {
//    showGameLogo()
//    showGameLogo()
//
//    showEnemy("Гоблин", 5)
//    showEnemy("Орк", 12)
//
//    spawnEnemy("Волк")
//    spawnEnemy("Дракон", isBoss = true)
//
//    spawnEnemy("Рыцарь", 300)
//    spawnEnemy("Король Тьмы", 500, true)
//
//    val xpForLevel5 = calculateXP(5)
//    println("Опыт для 5 уровня: $xpForLevel5")
//
//    val hasSword = checkInventory("Меч")
//    println("Есть ли Меч в инвентаре: $hasSword")
//    val hasPotion = checkInventory("Зелье")
//    println("Есть ли Зелье в инвентаре: $hasPotion")
//
//    castSpell()
//    castSpell("Огненный шар")
//    castSpell("Ледяная стрела", 50)
//
//    val weapon1 = createWeapon("Меч")
//    println(weapon1)
//    val weapon2 = createWeapon("Лук", 25)
//    println(weapon2)
//    val weapon3 = createWeapon(30, true)
//    println(weapon3)
//
//    heal()
//    heal(25)
//    heal(50, true)
//}
//
//fun showGameLogo() {
//    println("=== EPIC QUEST ===")
//}
//
//fun showEnemy(name: String, level: Int) {
//    println("Враг: $name (Уровень: $level)")
//}
//
//fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
//    if (isBoss) {
//        println("Враг: $name (Здоровье: $health HP | БОСС!)")
//    } else {
//        println("Враг: $name (Здоровье: $health HP)")
//    }
//}
//
//fun calculateXP(level: Int): Int {
//    return level * 1000
//}
//
//fun checkInventory(item: String): Boolean {
//    val inventory = listOf("Меч", "Щит", "Лук")
//    return item in inventory
//}
//
//fun castSpell() {
//    println("Каст случайного заклинания!")
//}
//
//fun castSpell(spell: String) {
//    println("Каст заклинания $spell!")
//}
//
//fun castSpell(spell: String, power: Int) {
//    println("Каст $spell с силой $power!")
//}
//
//fun createWeapon(name: String): String {
//    return "Оружие: $name"
//}
//
//fun createWeapon(name: String, damage: Int): String {
//    return "Оружие: $name (Урон: $damage)"
//}
//
//fun createWeapon(damage: Int, isMagic: Boolean): String {
//    if (isMagic) {
//        return "Магическое оружие (Урон: $damage)"
//    } else {
//        return "Обычное оружие (Урон: $damage)"
//    }
//}
//
//fun heal() {
//    println("Лечение: +10 HP")
//}
//
//fun heal(amount: Int) {
//    println("Лечение: +$amount HP")
//}
//
//fun heal(amount: Int, isPotion: Boolean) {
//    if (isPotion) {
//        println("Выпито зелье (+$amount HP)")
//    } else {
//        println("Заклинание лечения (+$amount HP)")
//    }
//}

