# AircraftWar
## 实验一
### 完成部分
- 每隔一定周期随机产生一架普通敌机或精英敌机；
- 精英敌机按设定周期直射子弹；
- 精英敌机坠毁后随机产生某种向下飞行的道具；
- 英雄机碰撞道具后， 道具自动生效；
- 加血道具可使英雄机恢复一定血量， 但不超过初始值；
- 火力道具和炸弹道具无需具体实现， 生效时只需在控制台打印“ FireSupplyactive!” “ BombSupply active!” 。
### UML图
- [实验一UML图](uml/lab1_Inheritence.puml)：熟练使用抽象、集成。

## 实验二
### 完成部分
- 使用工厂模式重新完成敌机、道具的创建以及使用
  - [敌机工厂UML图](uml/lab2_EnemyFactory.puml)
  - [道具工厂UML图](uml/lab2_PropFactory.puml)
- 使用单例模式重写英雄机
  - [单例模式UML图](uml/lab2_Singleton.puml)