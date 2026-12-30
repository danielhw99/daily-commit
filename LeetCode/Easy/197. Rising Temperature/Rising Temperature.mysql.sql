SELECT current.id
  FROM Weather current
  JOIN Weather previous
    ON DATEDIFF(current.recordDate, previous.recordDate)=1
 WHERE current.temperature > previous.temperature;