# 数字华容道（HuarongRoad）

一个使用 Java Swing 编写的数字华容道小游戏，保留课程设计时期的原始实现与代码结构。

![难度选择界面](docs/menu.png)

![游戏界面](docs/gameplay.png)

## 功能

- 支持 3×3、4×4、5×5、6×6、7×7、8×8、10×10 七种规格
- 选择规格后点击右下角的“开”开始，并随机打乱棋盘
- 点击与空白格同一行或同一列的方块，可将整段方块滑动到空白位置
- 实时记录并显示用时和移动步数
- 完成拼图后弹出提示，并在右下角显示“重”按钮，可返回难度选择
- 提供“设置和初始化游戏界面”“判断游戏是否完成”“移动棋子”“初始化游戏界面”“规格选择界面”等功能模块

## 运行环境

- JDK 17 或更高版本
- Eclipse（可选，项目已附带 Eclipse 工程文件）

## 运行方式

### Eclipse

1. 打开 Eclipse，选择 `File -> Import -> General -> Existing Projects into Workspace`
2. 选择本目录 `HuarongRoad`
3. 打开 `src/Main.java`，运行 `main` 方法

### 命令行

```bash
javac -encoding UTF-8 -d bin src/Main.java
java -cp bin Main
```

## 操作说明

1. 在启动界面选择棋盘规格。
2. 点击棋盘右下角的“开”开始游戏，数字会被随机打乱。
3. 点击空白格同一行或同一列的方块进行移动。
4. 将数字按从左到右、从上到下的顺序排列，空白格留在右下角即完成游戏。
5. 完成后点击右下角的“重”，可重新选择规格。

## 项目结构

```text
HuarongRoad/
├── src/
│   └── Main.java
├── docs/
│   ├── menu.png
│   └── gameplay.png
├── .classpath
├── .project
├── .gitignore
└── README.md
```

## 说明

本项目按原始课设代码整理，未对游戏逻辑和代码结构做重构。源码中的 `show()`、`hide()` 属于早期 Swing 写法，编译时可能出现弃用提示，不影响正常运行。
